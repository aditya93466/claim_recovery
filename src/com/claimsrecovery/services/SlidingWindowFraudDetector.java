package com.claimsrecovery.services;

import com.claimsrecovery.models.Claim;
import com.claimsrecovery.enums.ClaimType;
import com.claimsrecovery.util.State;

public class SlidingWindowFraudDetector implements FraudDetectionService {
    @Override
    public boolean isSuspicious(Claim claim) {
        boolean suspicious = claim.claimType == ClaimType.ACCIDENT && claim.claimAmount >= 400000;
        if (suspicious) {
            State.recordSuspicious();
            System.out.println("🚨 Suspicious claim detected: " + claim.claimId);
        }
        return suspicious;
    }
}
