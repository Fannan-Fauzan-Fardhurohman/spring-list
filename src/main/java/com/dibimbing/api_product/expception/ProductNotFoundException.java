package com.dibimbing.api_product.expception;

public class ProductNotFoundException extends RuntimeException{
  public ProductNotFoundException(String message){
    super(message);
  }
}
