package com.example.demo.Controller;
import com.example.demo.Dto.LoginRequest;
import com.example.demo.Model.User;
import com.example.demo.Security.JwtUtil;
import com.example.demo.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        System.out.println("register");
        return authService.registerUser(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        String result = authService.loginUser(request.getUsername(), request.getPassword());

        if (result.equals("LOGIN_SUCCESS")) {
            String token = jwtUtil.generateToken(request.getUsername());
            return token; // Return JWT token
        }
        return "Invalid Credentials";
    }
}