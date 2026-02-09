package com.example.ecom.dto;

import jakarta.validation.constraints.*;

public class CartDtos {
  public static class AddReq {
    @NotBlank public String productId;
    @Min(1) public int quantity;
  }
  public static class UpdateReq {
    @Min(1) public int quantity;
  }
}
