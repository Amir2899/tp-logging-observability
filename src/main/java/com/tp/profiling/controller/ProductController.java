package com.tp.profiling.controller;

import com.tp.profiling.model.Product;
import com.tp.profiling.service.ShopService;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*") // Autorise le frontend à appeler l'API
public class ProductController {

    @Autowired
    private ShopService shopService;

    // Simulation d'un utilisateur connecté via un Header HTTP
    private void simulateUserContext(String userId) {
        if (userId == null || userId.isEmpty()) userId = "anonymous";
        MDC.put("userId", userId);
    }

    @GetMapping
    public List<Product> getAll(@RequestHeader(value = "X-User-ID", defaultValue = "WebUser") String userId) {
        simulateUserContext(userId);
        return shopService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getOne(@PathVariable int id, @RequestHeader(value = "X-User-ID", defaultValue = "WebUser") String userId) {
        simulateUserContext(userId);
        return shopService.getProductById(id);
    }

    @PostMapping
    public Product add(@RequestBody Product product, @RequestHeader(value = "X-User-ID", defaultValue = "WebUser") String userId) {
        simulateUserContext(userId);
        return shopService.addProduct(product);
    }

    @PutMapping("/{id}")
    public Product update(@RequestBody Product product, @PathVariable int id, @RequestHeader(value = "X-User-ID", defaultValue = "WebUser") String userId) {
        simulateUserContext(userId);
        product.setId(id); // S'assurer que l'ID est bien celui de l'URL
        return shopService.updateProduct(product);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id, @RequestHeader(value = "X-User-ID", defaultValue = "WebUser") String userId) {
        simulateUserContext(userId);
        shopService.deleteProduct(id);
    }
}