package com.claimsrecovery.models;

import com.claimsrecovery.enums.*;

public class ProcessedClaimRecord {
    public String claimId;
    public String policyNumber;
    public int claimAmount;
    public ClaimType claimType;
    public PriorityLevel priorityLevel;
    public ClaimStatus finalStatus;
    public int attempts;

    public ProcessedClaimRecord(String claimId, String policyNumber, int amount,
                                ClaimType type, PriorityLevel priority,
                                ClaimStatus status, int attempts) {
        this.claimId = claimId;
        this.policyNumber = policyNumber;
        this.claimAmount = amount;
        this.claimType = type;
        this.priorityLevel = priority;
        this.finalStatus = status;
        this.attempts = attempts;
    }
}
