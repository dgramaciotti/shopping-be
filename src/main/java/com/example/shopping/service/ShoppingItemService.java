package com.example.shopping.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.shopping.model.ShoppingItem;
import com.example.shopping.repository.ShoppingItemRepository;


@Service
public class ShoppingItemService {
    private final ShoppingItemRepository repo;

    public ShoppingItemService(ShoppingItemRepository repo){
        this.repo = repo;
    }

    public ShoppingItem createItem(ShoppingItem item) {
        item.setCost(item.getPrice() * item.getQuantity());
        return repo.save(item);
    }

    public void deleteItem(Long id) {
        repo.deleteById(id);
    }

    public ShoppingItem updateItem(ShoppingItem item) {
        item.setCost(item.getPrice() * item.getQuantity());
        return repo.save(item);
    }

    public List<ShoppingItem> getAll(){
        return repo.findAll();
    }

    public Optional<ShoppingItem> getItem(long id) {
        return repo.findById(id);
    }
}
