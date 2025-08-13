package com.claimsrecovery.services;

import com.claimsrecovery.models.Claim;

public interface FraudDetectionService {
    boolean isSuspicious(Claim claim);
}
