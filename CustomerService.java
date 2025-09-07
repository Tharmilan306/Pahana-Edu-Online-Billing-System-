package com.pahanaedu.billing.service;

import com.pahanaedu.billing.entity.Customer;
import com.pahanaedu.billing.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public Customer create(Customer c) { return repo.save(c); }
    public Customer update(Long id, Customer c) {
        Customer existing = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Customer not found"));
        existing.setAccountNumber(c.getAccountNumber());
        existing.setName(c.getName());
        existing.setAddress(c.getAddress());
        existing.setPhone(c.getPhone());
        existing.setUnitsConsumed(c.getUnitsConsumed());
        return repo.save(existing);
    }
    public void delete(Long id) { repo.deleteById(id); }
    public List<Customer> all() { return repo.findAll(); }
    public Customer byId(Long id) { return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Customer not found")); }
}
