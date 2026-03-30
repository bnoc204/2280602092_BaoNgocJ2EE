package com.example.lebaongoc2092J2EE.service;

import com.example.lebaongoc2092J2EE.model.CartItem;
import com.example.lebaongoc2092J2EE.entity.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.*;

@Service
@SessionScope
public class CartService {
    private Map<Integer, CartItem> cartItems = new HashMap<>();

    // Add to cart or update quantity
    public void addToCart(Product product, Integer quantity) {
        if (cartItems.containsKey(product.getId())) {
            CartItem item = cartItems.get(product.getId());
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            CartItem item = new CartItem(
                    product.getId(),
                    product.getName(),
                    product.getPrice(),
                    quantity,
                    product.getImage()
            );
            cartItems.put(product.getId(), item);
        }
    }

    // Get all items in cart
    public Collection<CartItem> getCartItems() {
        return cartItems.values();
    }

    // Get item from cart
    public CartItem getCartItem(Integer productId) {
        return cartItems.get(productId);
    }

    // Remove item from cart
    public void removeFromCart(Integer productId) {
        cartItems.remove(productId);
    }

    // Update quantity
    public void updateQuantity(Integer productId, Integer quantity) {
        if (cartItems.containsKey(productId)) {
            CartItem item = cartItems.get(productId);
            if (quantity <= 0) {
                cartItems.remove(productId);
            } else {
                item.setQuantity(quantity);
            }
        }
    }

    // Get total price
    public Double getTotalPrice() {
        return cartItems.values().stream()
                .mapToDouble(CartItem::getTotalPrice)
                .sum();
    }

    // Get total items count
    public Integer getTotalItemsCount() {
        return cartItems.values().stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }

    // Clear cart
    public void clearCart() {
        cartItems.clear();
    }

    // Check if cart is empty
    public boolean isEmpty() {
        return cartItems.isEmpty();
    }

    // Get cart size
    public Integer getCartSize() {
        return cartItems.size();
    }
}
