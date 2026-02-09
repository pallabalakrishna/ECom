package com.example.ecom.controller;

import com.example.ecom.dto.AuthDtos.*;
import com.example.ecom.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins="http://localhost:4200")
public class AuthController {

  private final AuthService auth;

  public AuthController(AuthService auth) {
    this.auth = auth;
  }

  @PostMapping("/register")
  public AuthRes register(@Valid @RequestBody RegisterReq req) {
    return auth.register(req);
  }

  @PostMapping("/login")
  public AuthRes login(@Valid @RequestBody LoginReq req) {
    return auth.login(req);
  }
}
