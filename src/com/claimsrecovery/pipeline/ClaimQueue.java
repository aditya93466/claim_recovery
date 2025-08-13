package com.claimsrecovery.pipeline;

import com.claimsrecovery.models.Claim;

public interface ClaimQueue {
    void enqueue(Claim claim) throws InterruptedException;
    Claim dequeue() throws InterruptedException;
}
