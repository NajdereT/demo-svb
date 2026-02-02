package com.example.demo.security;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Getter;
import lombok.Setter;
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
@Setter
@Getter
class LoginRequest {

  /**
   * -- GETTER --
   *  Gets username.
   *
   *
   * -- SETTER --
   *  Sets username.
   *
   @return the username
    * @param username the username
   */
  private String username;
  /**
   * -- GETTER --
   *  Gets password.
   *
   *
   * -- SETTER --
   *  Sets password.
   *
   @return the password
    * @param password the password
   */
  private String password;

}

/**
 * The type Login response.
 */
@Setter
@Getter
class LoginResponse {

  /**
   * -- GETTER --
   *  Gets token.
   *
   *
   * -- SETTER --
   *  Sets token.
   *
   @return the token
    * @param token the token
   */
  private String token;

  /**
   * Instantiates a new Login response.
   *
   * @param token the token
   */
  public LoginResponse(String token) {
    this.token = token;
  }

}