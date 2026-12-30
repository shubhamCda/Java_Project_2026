package com.ecom.inventoryservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/inventory")
@RestController
public class InventoryController {

    @GetMapping("/{productId}")
    public String checkInventory(@PathVariable String productId){
        return productId.equals("1") ? "In STOCK" : "Out of Stock";
    }
}
