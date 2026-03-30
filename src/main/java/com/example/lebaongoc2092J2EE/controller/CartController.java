package com.example.lebaongoc2092J2EE.controller;

import com.example.lebaongoc2092J2EE.entity.Order;
import com.example.lebaongoc2092J2EE.entity.Product;
import com.example.lebaongoc2092J2EE.service.CartService;
import com.example.lebaongoc2092J2EE.service.ProductService;
import com.example.lebaongoc2092J2EE.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/cart")
public class CartController {
    @Autowired
    private CartService cartService;

    @Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    // Add product to cart
    @PostMapping("/add/{productId}")
    public String addToCart(
            @PathVariable Integer productId,
            @RequestParam(defaultValue = "1") Integer quantity,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        // Check if user is logged in
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            redirectAttributes.addFlashAttribute("error", "⚠️ Vui lòng đăng nhập để thêm vào giỏ hàng!");
            return "redirect:/auth/login";
        }

        Product product = productService.getProductById(productId);
        if (product != null && quantity > 0) {
            cartService.addToCart(product, quantity);
            redirectAttributes.addFlashAttribute("message", 
                    "✅ Đã thêm " + quantity + " " + product.getName() + " vào giỏ hàng!");
        } else {
            redirectAttributes.addFlashAttribute("error", "❌ Sản phẩm hoặc số lượng không hợp lệ");
        }

        return "redirect:/";
    }

    // View cart page
    @GetMapping("")
    public String viewCart(Model model) {
        model.addAttribute("cartItems", cartService.getCartItems());
        model.addAttribute("totalPrice", cartService.getTotalPrice());
        model.addAttribute("totalItems", cartService.getTotalItemsCount());
        model.addAttribute("cartSize", cartService.getCartSize());
        return "cart";
    }

    // Remove item from cart
    @GetMapping("/remove/{productId}")
    public String removeFromCart(
            @PathVariable Integer productId,
            RedirectAttributes redirectAttributes) {

        cartService.removeFromCart(productId);
        redirectAttributes.addFlashAttribute("message", "❌ Product removed from cart");
        return "redirect:/cart";
    }

    // Update quantity
    @PostMapping("/update/{productId}")
    public String updateQuantity(
            @PathVariable Integer productId,
            @RequestParam Integer quantity,
            RedirectAttributes redirectAttributes) {

        cartService.updateQuantity(productId, quantity);
        redirectAttributes.addFlashAttribute("message", "📦 Cart updated");
        return "redirect:/cart";
    }

    // Checkout page
    @GetMapping("/checkout")
    public String checkoutPage(Model model) {
        if (cartService.isEmpty()) {
            return "redirect:/cart";
        }

        model.addAttribute("cartItems", cartService.getCartItems());
        model.addAttribute("totalPrice", cartService.getTotalPrice());
        model.addAttribute("totalItems", cartService.getTotalItemsCount());
        return "checkout";
    }

    // Process checkout
    @PostMapping("/process")
    public String processCheckout(
            @RequestParam String fullName,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam String address,
            @RequestParam String city,
            @RequestParam String state,
            @RequestParam String zipCode,
            @RequestParam(required = false) String notes,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            redirectAttributes.addFlashAttribute("error", "⚠️ Vui lòng đăng nhập!");
            return "redirect:/auth/login";
        }

        if (cartService.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "❌ Giỏ hàng trống");
            return "redirect:/cart";
        }

        try {
            // Create order with shipping information
            Order order = orderService.createOrder(
                    cartService.getCartItems(),
                    userId,
                    fullName,
                    email,
                    phone,
                    address,
                    city,
                    state,
                    zipCode,
                    notes != null ? notes : ""
            );

            // Clear cart
            cartService.clearCart();

            // Redirect to success page
            return "redirect:/cart/success/" + order.getId();
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "❌ Lỗi xử lý đơn hàng: " + e.getMessage());
            return "redirect:/cart/checkout";
        }
    }

    // Order success page
    @GetMapping("/success/{orderId}")
    public String orderSuccess(
            @PathVariable Integer orderId,
            Model model) {

        Order order = orderService.getOrderById(orderId);
        if (order != null) {
            model.addAttribute("order", order);
            return "order-success";
        }

        return "redirect:/";
    }

    // Clear cart
    @GetMapping("/clear")
    public String clearCart(RedirectAttributes redirectAttributes) {
        cartService.clearCart();
        redirectAttributes.addFlashAttribute("message", "🗑️ Cart cleared");
        return "redirect:/cart";
    }
}
