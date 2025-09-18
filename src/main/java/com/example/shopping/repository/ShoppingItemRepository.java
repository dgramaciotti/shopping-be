package com.example.shopping.repository;

import org.springframework.stereotype.Repository;

import com.example.shopping.model.ShoppingItem;

import org.springframework.data.jpa.repository.JpaRepository;


@Repository
public interface ShoppingItemRepository extends JpaRepository<ShoppingItem, Long> {
    
}
