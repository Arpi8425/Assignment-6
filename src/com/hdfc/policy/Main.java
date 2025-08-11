package com.hdfc.policy;

import com.hdfc.policy.factory.PolicyFactory;
import com.hdfc.policy.models.*;
import com.hdfc.policy.services.PolicyService;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        PolicyService service = PolicyService.getInstance();

        // Add Customers
        Customer c1 = new Customer("C001", "Arpita", 30);
        Customer c2 = new Customer("C002", "kanan", 40);

        service.addCustomer(c1);
        service.addCustomer(c2);

        // Add Policies via Factory
        Policy p1 = PolicyFactory.createPolicy("LIFE", "P001", 1000, 10);
        Policy p2 = PolicyFactory.createPolicy("HEALTH", "P002", 1500, 5);
        Policy p3 = PolicyFactory.createPolicy("TERM", "P003", 800, 15);
        Policy p4 = PolicyFactory.createPolicy("LIFE", "P004", 1200, 8);

        service.addPolicyToCustomer("C001", p1);
        service.addPolicyToCustomer("C001", p2);
        service.addPolicyToCustomer("C002", p3);
        service.addPolicyToCustomer("C002", p4);

        // Print All Customers and Policies
        System.out.println("\n=== All Customers ===");
        service.printAllCustomers();

        // Total Maturity Amount for Customer
        System.out.println("\n=== Maturity Amounts ===");
        System.out.println("Total maturity for Alice: " + service.getTotalMaturityAmount("C001"));
        System.out.println("Total maturity for Bob: " + service.getTotalMaturityAmount("C002"));

        // Display policies sorted by premium
        System.out.println("\n=== Policies Sorted by Premium ===");
        service.displayPoliciesSortedByPremium();

        // Export Map<String, List<String>>
        System.out.println("\n=== Exported Customer Policy Map ===");
        Map<String, List<String>> exportMap = service.exportCustomerPolicyData();
        exportMap.forEach((name, policies) ->
                System.out.println(name + " → " + String.join(", ", policies)));

        // Iterate using Java 8 forEach, keySet, and entrySet
        System.out.println("\n=== Iterating Policies for Alice ===");
        Customer alice = c1;
        System.out.println("Using keySet():");
        for (String key : alice.getPolicies().keySet()) {
            System.out.println(key);
        }

        System.out.println("\nUsing entrySet():");
        for (Map.Entry<String, Policy> entry : alice.getPolicies().entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue().getClass().getSimpleName());
        }

        System.out.println("\nUsing forEach():");
        alice.getPolicies().forEach((k, v) ->
                System.out.println(k + ": " + v.getPremiumAmount()));

        // Remove a policy
        System.out.println("\n=== Removing a Policy from Arpita ===");
        service.removePolicyFromCustomer("C001", "P001");
        service.printAllCustomers();

        // Remove a customer
        System.out.println("\n=== Removing Customer kanan ===");
        service.removeCustomer("C002");
        service.printAllCustomers();
    }
}
