package com.pahanaedu.billing.service;

import com.pahanaedu.billing.entity.Item;
import com.pahanaedu.billing.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {
    private final ItemRepository repo;

    public ItemService(ItemRepository repo) { this.repo = repo; }

    public Item create(Item i) { return repo.save(i); }
    public Item update(Long id, Item i) {
        Item existing = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Item not found"));
        existing.setCode(i.getCode());
        existing.setName(i.getName());
        existing.setUnitPrice(i.getUnitPrice());
        return repo.save(existing);
    }
    public void delete(Long id) { repo.deleteById(id); }
    public List<Item> all() { return repo.findAll(); }
    public Item byId(Long id) { return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Item not found")); }
}
