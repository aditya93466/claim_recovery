package com.claimsrecovery.pipeline;

import com.claimsrecovery.enums.ClaimStatus;
import com.claimsrecovery.exceptions.ClaimProcessingException;
import com.claimsrecovery.exceptions.TransientProcessingException;
import com.claimsrecovery.exceptions.PermanentProcessingException;
import com.claimsrecovery.models.Claim;
import com.claimsrecovery.services.ClaimProcessor;
import com.claimsrecovery.utils.AuditLogger;
import com.claimsrecovery.util.State;

import java.util.concurrent.locks.Lock;

public class Consumer implements Runnable {
    private final ClaimProcessor processor;

    public Consumer(ClaimProcessor processor) {
        this.processor = processor;
    }

    @Override
    public void run() {
        while (!State.isFinished()) {
            Claim claim = State.dequeue();
            if (claim == null) continue;

            Lock lock = State.getPolicyLock(claim.policyNumber);
            lock.lock();
            try {
                if (!State.markProcessing(claim.claimId)) {
                    continue;
                }

                try {
                    ClaimStatus status = processor.process(claim);
                    AuditLogger.log(claim, status);
                    State.updateSummary(claim, status);

                } catch (TransientProcessingException e) {
                    if (claim.attempt < State.config.retryLimit) {
                        claim.attempt++;
                        State.enqueue(claim);
                    } else {
                        AuditLogger.log(claim, ClaimStatus.REJECTED);
                        State.updateSummary(claim, ClaimStatus.REJECTED);
                    }

                } catch (PermanentProcessingException e) {
                    AuditLogger.log(claim, ClaimStatus.REJECTED);
                    State.updateSummary(claim, ClaimStatus.REJECTED);

                } catch (ClaimProcessingException e) {
                    e.printStackTrace();
                    AuditLogger.log(claim, ClaimStatus.REJECTED);
                    State.updateSummary(claim, ClaimStatus.REJECTED);
                }

            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
            } finally {
                lock.unlock();
            }
        }
    }
}
