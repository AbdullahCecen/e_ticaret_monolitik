package com.abdullah.e_ticaret.domain.user.web;

import com.abdullah.e_ticaret.domain.user.impl.User;
import com.abdullah.e_ticaret.domain.user.impl.UserServiceImpl;
import com.abdullah.e_ticaret.library.response.BaseResponse;
import com.abdullah.e_ticaret.security.jwt.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserServiceImpl userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<BaseResponse<Map<String, Object>>> login(@RequestBody LoginRequest request) {
        try {
            logger.info("Login attempt for email: {}", request.getEmail());
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
            SecurityContextHolder.getContext().setAuthentication(authentication);
            User user = userService.findUserByEmail(request.getEmail());
            logger.info("User found: id={}, email={}, role={}", user.getId(), user.getEmail(), user.getRole());
            String role = user.getRole().startsWith("ROLE_") ? user.getRole().replace("ROLE_", "") : user.getRole();
            String token = jwtUtil.generateToken(user.getEmail(), role, user.getId());
            Map<String, Object> data = new HashMap<>();
            data.put("token", token);
            data.put("role", role);
            data.put("userId", user.getId());
            logger.info("Token generated for user: {}", user.getEmail());
            return ResponseEntity.ok(BaseResponse.success(data));
        } catch (BadCredentialsException e) {
            logger.error("Invalid credentials for email: {}", request.getEmail());
            return ResponseEntity.status(401).body(BaseResponse.error(401, "Invalid email or password"));
        } catch (Exception e) {
            logger.error("Login error for email: {}, message: {}", request.getEmail(), e.getMessage());
            return ResponseEntity.status(500).body(BaseResponse.error(500, "Internal server error: " + e.getMessage()));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<BaseResponse<Map<String, Object>>> register(@RequestBody RegisterRequest request) {
        try {
            logger.info("Register attempt for email: {}", request.getEmail());
            UserRequest userRequest = new UserRequest();
            userRequest.setEmail(request.getEmail());
            userRequest.setPassword(request.getPassword());
            userRequest.setUserName(request.getUserName());
            userRequest.setRole(request.getRole() != null ? request.getRole() : "USER");
            userService.create(userRequest);
            User user = userService.findUserByEmail(request.getEmail());
            logger.info("User registered: id={}, email={}, role={}", user.getId(), user.getEmail(), user.getRole());
            String role = user.getRole().startsWith("ROLE_") ? user.getRole().replace("ROLE_", "") : user.getRole();
            String token = jwtUtil.generateToken(user.getEmail(), role, user.getId());
            Map<String, Object> data = new HashMap<>();
            data.put("token", token);
            data.put("role", role);
            data.put("userId", user.getId());
            logger.info("Token generated for registered user: {}", user.getEmail());
            return ResponseEntity.ok(BaseResponse.success(data));
        } catch (Exception e) {
            logger.error("Registration error for email: {}, message: {}", request.getEmail(), e.getMessage());
            return ResponseEntity.status(400).body(BaseResponse.error(400, "Registration failed: " + e.getMessage()));
        }
    }
}

class LoginRequest {
    private String email;
    private String password;

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}

class RegisterRequest {
    private String email;
    private String password;
    private String userName;
    private String role;

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}