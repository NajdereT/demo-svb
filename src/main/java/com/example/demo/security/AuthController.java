package com.example.demo.security;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;


/**
 * The type Auth controller.
 */
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Get JWT token for API calls")
public class AuthController {

  @Autowired
  private JwtUtil jwtUtil;

  @Autowired
  private UserDetailsService userDetailsService;

  @Autowired
  private PasswordEncoder passwordEncoder;

  /**
   * Login response entity.
   *
   * @param request the request
   * @return the response entity
   */
  @PostMapping("/login")
  @Operation(summary = "Get JWT Token", description = "Login to receive a JWT token for API authentication")
  public ResponseEntity<?> login(@RequestBody LoginRequest request) {
    try {
      var userDetails = userDetailsService.loadUserByUsername(request.getUsername());

      if (passwordEncoder.matches(request.getPassword(), userDetails.getPassword())) {
        String token = jwtUtil.generateToken(request.getUsername());
        return ResponseEntity.ok(new LoginResponse(token));
      }

      return ResponseEntity.status(401).body("Invalid credentials");
    } catch (Exception e) {
      return ResponseEntity.status(401).body("Invalid credentials");
    }
  }
}

/**
 * The type Login request.
 */
class LoginRequest {

  private String username;
  private String password;

  /**
   * Gets username.
   *
   * @return the username
   */
  public String getUsername() {
    return username;
  }

  /**
   * Sets username.
   *
   * @param username the username
   */
  public void setUsername(String username) {
    this.username = username;
  }

  /**
   * Gets password.
   *
   * @return the password
   */
  public String getPassword() {
    return password;
  }

  /**
   * Sets password.
   *
   * @param password the password
   */
  public void setPassword(String password) {
    this.password = password;
  }
}

/**
 * The type Login response.
 */
class LoginResponse {

  private String token;

  /**
   * Instantiates a new Login response.
   *
   * @param token the token
   */
  public LoginResponse(String token) {
    this.token = token;
  }

  /**
   * Gets token.
   *
   * @return the token
   */
  public String getToken() {
    return token;
  }

  /**
   * Sets token.
   *
   * @param token the token
   */
  public void setToken(String token) {
    this.token = token;
  }
}