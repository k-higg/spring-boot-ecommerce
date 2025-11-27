package com.ecommerce.services;

public interface CheckoutService {
    PurchaseResponse placeOrder(Purchase purchase);
}
