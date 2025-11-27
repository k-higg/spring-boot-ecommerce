package com.d288.ecommerce.services;

import com.d288.ecommerce.entities.Cart;
import com.d288.ecommerce.entities.CartItem;
import com.d288.ecommerce.entities.Customer;

import lombok.*;

import java.util.Set;

@Getter
@Setter
public class Purchase {
    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;

}
