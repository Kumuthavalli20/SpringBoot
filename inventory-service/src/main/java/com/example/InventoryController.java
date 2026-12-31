package com.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InventoryController {

    @GetMapping("/inventory/{productId}")
    public String checkInventory(@PathVariable("productId") int productId) {
        if (productId <= 0) {
            return "INVALID PRODUCT ID";
        }
        return productId <= 100 ? "AVAILABLE" : "OUT_OF_STOCK";
    }
}
