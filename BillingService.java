package com.pahanaedu.billing.service;

import com.pahanaedu.billing.entity.Bill;
import com.pahanaedu.billing.entity.Customer;
import com.pahanaedu.billing.entity.Item;
import com.pahanaedu.billing.repository.BillRepository;
import com.pahanaedu.billing.repository.CustomerRepository;
import com.pahanaedu.billing.repository.ItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BillingService {
    private final BillRepository billRepo;
    private final CustomerRepository customerRepo;
    private final ItemRepository itemRepo;

    public BillingService(BillRepository billRepo, CustomerRepository customerRepo, ItemRepository itemRepo) {
        this.billRepo = billRepo;
        this.customerRepo = customerRepo;
        this.itemRepo = itemRepo;
    }

    @Transactional
    public Bill createBill(Long customerId, Long itemId, int quantity) {
        Customer customer = customerRepo.findById(customerId).orElseThrow(() -> new IllegalArgumentException("Customer not found"));
        Item item = itemRepo.findById(itemId).orElseThrow(() -> new IllegalArgumentException("Item not found"));
        Bill bill = new Bill();
        bill.setCustomer(customer);
        bill.setItem(item);
        bill.setQuantity(quantity);
        double subtotal = item.getUnitPrice() * quantity;
        double tax = subtotal * 0.08; // 8% tax example
        bill.setSubtotal(subtotal);
        bill.setTax(tax);
        bill.setTotal(subtotal + tax);
        return billRepo.save(bill);
    }
}
