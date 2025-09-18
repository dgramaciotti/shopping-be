package com.example.shopping.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.shopping.model.ShoppingItem;
import com.example.shopping.service.ShoppingItemService;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/items")
public class ShoppingItemController {

    private final ShoppingItemService service;

    public ShoppingItemController(ShoppingItemService service) {
        this.service = service;
    }

    @GetMapping
    public List<ShoppingItem> getAll() {
        return this.service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShoppingItem> getItem(@PathVariable Long id) {
        Optional<ShoppingItem> item = this.service.getItem(id);
        if(item.isPresent()){
            return ResponseEntity.ok(item.get());
        } else {
            return ResponseEntity.notFound().build();
        }

    }

    @PostMapping
    public ShoppingItem createItem(@RequestBody ShoppingItem item) {
        return this.service.createItem(item);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ShoppingItem> updateItem(
            @PathVariable Long id, 
            @RequestBody ShoppingItem item) {
        Optional<ShoppingItem> dbItem = this.service.getItem(id);
        if (!dbItem.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        item.setId(id);
        ShoppingItem updatedItem = service.updateItem(item);
        return ResponseEntity.ok(updatedItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        Optional<ShoppingItem> dbItem = this.service.getItem(id);
        if (!dbItem.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        service.deleteItem(id);
        return ResponseEntity.noContent().build();
    }
    
    
}
