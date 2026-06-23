package com.dibimbing.api_product.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Model Layer
@Data
@NoArgsConstructor // new product()
@AllArgsConstructor // new product (1, samsung, 199)
public class Product {
  private Long id;
  private String name;
  private Long price;

}
