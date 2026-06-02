package com.backend.grimthars.config;

import com.backend.grimthars.product.entity.Product;
import com.backend.grimthars.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (productRepository.count() > 0) return;

        productRepository.saveAll(List.of(
                product("Laptop Pro 15", "Laptop haute performance 15 pouces", 1299.99, "Informatique", 10),
                product("Souris sans fil", "Souris ergonomique Bluetooth", 39.99, "Informatique", 50),
                product("Clavier mécanique", "Clavier RGB switches Cherry MX", 89.99, "Informatique", 30),
                product("Casque gaming", "Casque surround 7.1 avec micro", 79.99, "Audio", 25),
                product("Écran 27\"", "Moniteur 4K 144Hz IPS", 449.99, "Informatique", 15),
                product("Chaise gamer", "Chaise ergonomique réglable", 249.99, "Mobilier", 8),
                product("Webcam HD", "Webcam 1080p avec autofocus", 59.99, "Vidéo", 40),
                product("Disque SSD 1To", "SSD NVMe M.2 lecture 3500 Mo/s", 109.99, "Stockage", 20),
                product("Hub USB-C", "Hub 7 ports USB-C multifonction", 34.99, "Accessoires", 60),
                product("Tapis de souris XL", "Tapis gaming grande surface antidérapant", 19.99, "Accessoires", 100)
        ));
    }

    private Product product(String name, String description, Double price, String category, Integer stock) {
        Product p = new Product();
        p.setName(name);
        p.setDescription(description);
        p.setPrice(price);
        p.setCategory(category);
        p.setStock(stock);
        return p;
    }
}
