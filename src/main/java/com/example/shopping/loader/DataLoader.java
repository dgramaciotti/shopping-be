package com.example.shopping.loader;

import com.example.shopping.model.ShoppingItem;
import com.example.shopping.repository.ShoppingItemRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.io.InputStream;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final ShoppingItemRepository repo;

    public DataLoader(ShoppingItemRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        TypeReference<List<ShoppingItem>> typeRef = new TypeReference<>() {};
        
        InputStream inputStream = TypeReference.class.getResourceAsStream("/shopping-items.json");
        if (inputStream == null) {
            System.out.println("shopping-items.json not found!");
            return;
        }

        List<ShoppingItem> items = mapper.readValue(inputStream, typeRef);
        for (ShoppingItem item : items) {
            item.setCost(item.getPrice() * item.getQuantity());
        }
        repo.saveAll(items);
        System.out.println("Loaded " + items.size() + " shopping items.");
    }
}
