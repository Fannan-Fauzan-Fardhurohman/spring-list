package com.dibimbing.api_product.repository;

import com.dibimbing.api_product.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {

  List<Product> findAll();

  Optional<Product> findById(Long id);

  Product save(Product product);

  void delete(Long id);
}
