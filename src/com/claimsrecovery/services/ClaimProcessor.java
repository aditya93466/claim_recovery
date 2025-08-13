package com.claimsrecovery.services;

import com.claimsrecovery.models.Claim;
import com.claimsrecovery.enums.ClaimStatus;
import com.claimsrecovery.exceptions.ClaimProcessingException;

public interface ClaimProcessor {
    ClaimStatus process(Claim claim) throws ClaimProcessingException;
}
