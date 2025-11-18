package com.examinationsystem.controller;

import com.examinationsystem.dto.LoginDTO;
import com.examinationsystem.dto.SignupDTO;
import com.examinationsystem.model.User;
import com.examinationsystem.model.UserRole;
import com.examinationsystem.service.AuthService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("loginDTO", new LoginDTO());
        return "login";
    }

    @GetMapping("/signup")
    public String showSignupForm(Model model) {
        model.addAttribute("signupDTO", new SignupDTO());
        return "signup";
    }

    @PostMapping("/signup")
    public String processSignup(@ModelAttribute SignupDTO signupDTO,
                                RedirectAttributes redirectAttributes) {
        try {
            // Set default role if not selected
            if (signupDTO.getRole() == null) {
                signupDTO.setRole(UserRole.STUDENT);
            }

            User user = authService.registerUser(signupDTO);
            redirectAttributes.addFlashAttribute("success",
                    "Registration successful! Please login with your credentials.");
            return "redirect:/login?success=true";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            redirectAttributes.addFlashAttribute("signupDTO", signupDTO);
            return "redirect:/signup";
        }
    }

    @GetMapping("/dashboard")
    public String showDashboard() {
        // This will be handled by Spring Security based on user roles
        // You can customize this based on user role
        return "redirect:/exam/setup";
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}