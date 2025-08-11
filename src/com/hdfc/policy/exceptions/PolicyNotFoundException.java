package com.hdfc.policy.exceptions;

public class PolicyNotFoundException extends RuntimeException {
    public PolicyNotFoundException() {
        super("Policy not found.");
    }
}
