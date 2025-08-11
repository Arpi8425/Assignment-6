package com.hdfc.policy.services;

import com.hdfc.policy.exceptions.CustomerNotFoundException;
import com.hdfc.policy.exceptions.PolicyNotFoundException;
import com.hdfc.policy.models.*;
import com.hdfc.policy.repository.Repository;

import java.util.*;
import java.util.stream.Collectors;

public class PolicyService {
    private static final PolicyService INSTANCE = new PolicyService();

    private final Repository<Customer> customerRepo = new Repository<>();

    private PolicyService() {}

    public static PolicyService getInstance() {
        return INSTANCE;
    }

    public void addCustomer(Customer customer) {
        customerRepo.add(customer.getCustomerId(), customer);
    }

    public void removeCustomer(String customerId) throws CustomerNotFoundException {
        if (customerRepo.get(customerId) == null) throw new CustomerNotFoundException();
        customerRepo.remove(customerId);
    }

    public void addPolicyToCustomer(String customerId, Policy policy) {
        Customer customer = customerRepo.get(customerId);
        if (customer == null) throw new CustomerNotFoundException();
        customer.addPolicy(policy);
    }

    public void removePolicyFromCustomer(String customerId, String policyId) {
        Customer customer = customerRepo.get(customerId);
        if (customer == null) throw new CustomerNotFoundException();
        if (!customer.getPolicies().containsKey(policyId)) throw new PolicyNotFoundException();
        customer.removePolicy(policyId);
    }

    public double getTotalMaturityAmount(String customerId) {
        Customer customer = customerRepo.get(customerId);
        if (customer == null) throw new CustomerNotFoundException();
        return customer.getPolicies().values().stream()
                .mapToDouble(Policy::calculateMaturityAmount)
                .sum();
    }

    public void printAllCustomers() {
        customerRepo.getStorage().values().stream()
                .sorted(Comparator.comparing(Customer::getName))
                .forEach(c -> {
                    System.out.println("Customer: " + c.getName());
                    c.getPolicies().values().forEach(p -> {
                        System.out.println("  Policy: " + p.getPolicyId() + " - " + p.getClass().getSimpleName());
                    });
                });
    }

    public void displayPoliciesSortedByPremium() {
        List<Policy> allPolicies = customerRepo.getStorage().values().stream()
                .flatMap(c -> c.getPolicies().values().stream())
                .sorted(Comparator.comparingDouble(Policy::getPremiumAmount))
                .collect(Collectors.toList());

        allPolicies.forEach(p -> System.out.println(p.getPolicyId() + " - " + p.getPremiumAmount()));
    }

    public Map<String, List<String>> exportCustomerPolicyData() {
        Map<String, List<String>> export = new HashMap<>();
        for (Customer c : customerRepo.listAll()) {
            export.put(c.getName(),
                    c.getPolicies().values().stream().map(Policy::getPolicyId).collect(Collectors.toList()));
        }
        return export;
    }
}
