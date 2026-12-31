package com.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private final InventoryClient inventoryClient;

    public OrderController(InventoryClient inventoryClient) {
        this.inventoryClient = inventoryClient;
    }

    @GetMapping("/order/{productId}")
    public String placeOrder(@PathVariable("productId") int productId) {
        String status = inventoryClient.checkInventory(productId);
        return "AVAILABLE".equals(status) ? "ORDER PLACED" : status;
    }
}
