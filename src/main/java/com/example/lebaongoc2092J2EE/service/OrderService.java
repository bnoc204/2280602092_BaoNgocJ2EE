package com.example.lebaongoc2092J2EE.service;

import com.example.lebaongoc2092J2EE.entity.Order;
import com.example.lebaongoc2092J2EE.entity.OrderItem;
import com.example.lebaongoc2092J2EE.entity.User;
import com.example.lebaongoc2092J2EE.entity.Product;
import com.example.lebaongoc2092J2EE.model.CartItem;
import com.example.lebaongoc2092J2EE.repository.OrderRepository;
import com.example.lebaongoc2092J2EE.repository.OrderItemRepository;
import com.example.lebaongoc2092J2EE.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductService productService;

    // Create order from cart
    @Transactional
    public Order createOrder(Collection<CartItem> cartItems, Integer userId, 
                            String fullName, String email, String phoneNumber,
                            String address, String city, String state, 
                            String zipCode, String notes) {
        // Get or create user
        User user = userRepository.findById(userId)
                .orElseGet(() -> {
                    User newUser = new User();
                    newUser.setId(userId);
                    newUser.setName("Guest");
                    newUser.setEmail("guest@example.com");
                    newUser.setPassword("");
                    return userRepository.save(newUser);
                });

        // Calculate total price
        Double totalPrice = cartItems.stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();

        // Create order with shipping information
        Order order = new Order(user, totalPrice);
        order.setFullName(fullName);
        order.setEmail(email);
        order.setPhoneNumber(phoneNumber);
        order.setAddress(address);
        order.setCity(city);
        order.setState(state);
        order.setZipCode(zipCode);
        order.setNotes(notes);
        order.setOrderStatus("Pending");
        
        Order savedOrder = orderRepository.save(order);

        // Create order items
        for (CartItem cartItem : cartItems) {
            Product product = productService.getProductById(cartItem.getProductId());
            if (product != null) {
                OrderItem orderItem = new OrderItem(
                        savedOrder,
                        product,
                        cartItem.getProductName(),
                        cartItem.getPrice(),
                        cartItem.getQuantity()
                );
                orderItemRepository.save(orderItem);
            }
        }

        return savedOrder;
    }

    // Get order by ID
    public Order getOrderById(Integer id) {
        return orderRepository.findById(id).orElse(null);
    }

    // Get all orders
    public java.util.List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Delete order
    public void deleteOrder(Integer id) {
        orderRepository.deleteById(id);
    }
}
