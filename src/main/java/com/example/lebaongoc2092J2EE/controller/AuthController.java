package com.example.lebaongoc2092J2EE.controller;

import com.example.lebaongoc2092J2EE.entity.User;
import com.example.lebaongoc2092J2EE.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;

@Controller
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String loginPage(HttpSession session, Model model) {
        // If already logged in, redirect to home
        if (session.getAttribute("userId") != null) {
            return "redirect:/";
        }
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            RedirectAttributes redirectAttributes) {
        Optional<User> user = userService.login(email, password);
        
        if (user.isPresent()) {
            session.setAttribute("userId", user.get().getId());
            session.setAttribute("userEmail", user.get().getEmail());
            session.setAttribute("userName", user.get().getName());
            redirectAttributes.addFlashAttribute("message", "Đăng nhập thành công!");
            return "redirect:/";
        } else {
            redirectAttributes.addFlashAttribute("error", "Email hoặc mật khẩu không chính xác!");
            return "redirect:/auth/login";
        }
    }

    @GetMapping("/register")
    public String registerPage(HttpSession session) {
        // If already logged in, redirect to home
        if (session.getAttribute("userId") != null) {
            return "redirect:/";
        }
        return "register";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            @RequestParam String fullName,
            RedirectAttributes redirectAttributes) {
        
        // Validate
        if (!password.equals(confirmPassword)) {
            redirectAttributes.addFlashAttribute("error", "Mật khẩu không khớp!");
            return "redirect:/auth/register";
        }

        if (password.length() < 6) {
            redirectAttributes.addFlashAttribute("error", "Mật khẩu phải có ít nhất 6 ký tự!");
            return "redirect:/auth/register";
        }

        boolean success = userService.register(email, password, fullName);
        if (success) {
            redirectAttributes.addFlashAttribute("message", "Đăng ký thành công! Vui lòng đăng nhập.");
            return "redirect:/auth/login";
        } else {
            redirectAttributes.addFlashAttribute("error", "Email đã được sử dụng!");
            return "redirect:/auth/register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();
        redirectAttributes.addFlashAttribute("message", "Đã đăng xuất!");
        return "redirect:/";
    }
}
