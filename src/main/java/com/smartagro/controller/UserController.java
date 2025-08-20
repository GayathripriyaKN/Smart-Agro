package com.smartagro.controller;

import com.smartagro.dto.LoginRequest;
import com.smartagro.dto.SignupRequest;
import com.smartagro.entity.User;
import com.smartagro.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // allow frontend requests
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Signup
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest signupRequest) {
        User user = new User(signupRequest.getUsername(),
                             signupRequest.getEmail(),
                             signupRequest.getPassword());

        String message = userService.registerUser(user);
        return ResponseEntity.ok().body("{\"message\":\"" + message + "\"}");
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest, HttpSession session) {
        User user = userService.findByEmail(loginRequest.getEmail());
        if(user != null && user.getPassword().equals(loginRequest.getPassword())) {
            session.setAttribute("user", user); // store user in session
            return ResponseEntity.ok().body("{\"success\":true, \"username\":\"" + user.getUsername() + "\"}");
        } else {
            return ResponseEntity.status(401).body("{\"success\":false, \"message\":\"Invalid credentials!\"}");
        }
    }

    // Get current logged-in user
    @GetMapping("/current-user")
    public ResponseEntity<?> currentUser(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if(user != null) {
            return ResponseEntity.ok().body(user);
        } else {
            return ResponseEntity.status(401).body("{\"message\":\"No user logged in\"}");
        }
    }
}
