package com.example.ecom.dto;

import jakarta.validation.constraints.*;

public class AuthDtos {
  public static class RegisterReq {
    @Email @NotBlank public String email;
    @Size(min=6) public String password;
  }

  public static class LoginReq {
    @Email @NotBlank public String email;
    @NotBlank public String password;
  }

  public static class AuthRes {
    public String token;
    public String role;
    public String email;

    public AuthRes(String token, String role, String email) {
      this.token = token;
      this.role = role;
      this.email = email;
    }
  }
}
