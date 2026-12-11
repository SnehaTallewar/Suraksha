package com.suraksha.Suraksha.controller;
import java.util.Optional;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import com.suraksha.Suraksha.model.LocationRequest;
import com.suraksha.Suraksha.model.Users;
import com.suraksha.Suraksha.service.UserService;
import com.suraksha.Suraksha.service.TrustedContactsService;
@Controller
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private TrustedContactsService trustedContactsService;

    @GetMapping("/register")
    public String showRegisterForm() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String userName,
            @RequestParam String userContact,
            @RequestParam String userEmail,
            @RequestParam String password,
            Model model) {

        userService.register(userName, userContact, userEmail, password);
        return "redirect:/login";
    }
    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(
            @RequestParam String identifier,
            @RequestParam String password,
            Model model,
            HttpSession session) {

        Optional<Users> userOpt = userService.login(identifier, password);

        if (userOpt.isPresent()) {
            session.setAttribute("userId", userOpt.get().getUser_id());
            return "redirect:/dashboard";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }
    }
    @GetMapping("/dashboard")
    public String showDashboard(HttpSession session, Model model) {
        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        Users user = userService.getUserById(userId);

        model.addAttribute("userId", userId);
        model.addAttribute("userName", user.getUser_name());
        model.addAttribute("contacts", trustedContactsService.getContactsForUser(userId));
        return "dashboard";
    }
    @PostMapping("/update-location")
    @ResponseBody
    public String updateLocation(@RequestBody LocationRequest location, HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return "unauthorized";
        }
        userService.updateLocation(userId, location.getLat(), location.getLng());
        return "success";
    }
    }
