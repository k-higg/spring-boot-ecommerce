package com.d288.ecommerce.controllers;

import com.d288.ecommerce.services.Purchase;
import com.d288.ecommerce.services.PurchaseResponse;
import com.d288.ecommerce.services.CheckoutService;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/checkout")
@CrossOrigin("http://localhost:4200")
public class CheckoutController {
    @Autowired
    private CheckoutService checkoutService;


    @CrossOrigin("http://localhost:4200")
    @PostMapping("/purchase")
    public PurchaseResponse placeOrder(@Valid @RequestBody Purchase purchase) {
        return checkoutService.placeOrder(purchase);
    }

}
