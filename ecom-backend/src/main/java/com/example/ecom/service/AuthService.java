package com.example.ecom.service;

import com.example.ecom.config.JwtService;
import com.example.ecom.dto.AuthDtos.*;
import com.example.ecom.entity.*;
import com.example.ecom.repo.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

  private final UserRepo users;
  private final PasswordEncoder encoder;
  private final JwtService jwt;

  public AuthService(UserRepo users, PasswordEncoder encoder, JwtService jwt) {
    this.users = users;
    this.encoder = encoder;
    this.jwt = jwt;
  }

  public AuthRes register(RegisterReq req) {
    if (users.findByEmail(req.email.toLowerCase()).isPresent()) {
      throw new RuntimeException("Email already exists");
    }
    User u = new User();
    u.setEmail(req.email.toLowerCase());
    u.setPasswordHash(encoder.encode(req.password));
    u.setRole(Role.USER);
    u = users.save(u);

    String token = jwt.generate(u.getId(), u.getEmail(), u.getRole().name());
    return new AuthRes(token, u.getRole().name(), u.getEmail());
  }

  public AuthRes login(LoginReq req) {
    User u = users.findByEmail(req.email.toLowerCase())
      .orElseThrow(() -> new RuntimeException("Invalid credentials"));
    if (!encoder.matches(req.password, u.getPasswordHash())) {
      throw new RuntimeException("Invalid credentials");
    }
    String token = jwt.generate(u.getId(), u.getEmail(), u.getRole().name());
    return new AuthRes(token, u.getRole().name(), u.getEmail());
  }
}
