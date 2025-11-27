package com.d288.ecommerce.services;

import com.d288.ecommerce.dao.CartRepository;
import com.d288.ecommerce.dao.CartItemRepository;
import com.d288.ecommerce.entities.Cart;
import com.d288.ecommerce.entities.CartItem;
import com.d288.ecommerce.entities.Customer;
import com.d288.ecommerce.entities.StatusType;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService {
    @Autowired
    private CartRepository cartRepository;

    public CheckoutServiceImpl(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {
        Cart cart = purchase.getCart();

        if(cart.getId() != null && cart.getId() > 0) {
            cart = cartRepository.findById(cart.getId()).orElseThrow(() -> new RuntimeException("Cart not found"));
        } else {
            cart.setId(null);
        }

        Set<CartItem> cartItems = purchase.getCartItems();

        String orderTrackingNumber = UUID.randomUUID().toString();
        cart.setOrderTrackingNumber(orderTrackingNumber);
        cart.setStatus(StatusType.ordered);
        Cart finalCart = cart;
        cartItems.forEach(cartItem -> {
           finalCart.add(cartItem);
           cartItem.setCart(finalCart);
        });
        cartRepository.save(finalCart);

        return new PurchaseResponse(orderTrackingNumber);
    }
}
