package com.hdfc.policy.factory;

import com.hdfc.policy.models.*;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;

public class PolicyFactory {
    private static final Map<String, BiFunction<String, Double, Policy>> policyMap = new HashMap<>();

    static {
        policyMap.put("LIFE", (id, premium) -> new LifeInsurancePolicy(id, premium, 10));
        policyMap.put("HEALTH", (id, premium) -> new HealthInsurancePolicy(id, premium, 5));
        policyMap.put("TERM", (id, premium) -> new TermInsurancePolicy(id, premium, 15));
    }

    public static Policy createPolicy(String type, String policyId, double premium, int termYears) {
        switch (type.toUpperCase()) {
            case "LIFE":
                return new LifeInsurancePolicy(policyId, premium, termYears);
            case "HEALTH":
                return new HealthInsurancePolicy(policyId, premium, termYears);
            case "TERM":
                return new TermInsurancePolicy(policyId, premium, termYears);
            default:
                throw new IllegalArgumentException("Invalid policy type: " + type);
        }
    }
}
