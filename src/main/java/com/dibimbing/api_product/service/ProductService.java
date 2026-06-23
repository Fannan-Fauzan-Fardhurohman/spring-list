package com.dibimbing.api_product.service;

import com.dibimbing.api_product.model.Product;

import java.util.List;
import java.util.Map;

public interface ProductService {

  List<Product> getAllProducts();

  Product createProduct(Product product);

  Product updateProduct(Long id, Product updateProduct);

  Product patchProduct(Long id, Map<String, Object> updates);

  void deleteProduct(Long id);
}
