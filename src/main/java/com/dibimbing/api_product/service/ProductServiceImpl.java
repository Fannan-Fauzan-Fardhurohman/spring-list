package com.dibimbing.api_product.service;

import com.dibimbing.api_product.expception.ProductNotFoundException;
import com.dibimbing.api_product.model.Product;
import com.dibimbing.api_product.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ProductServiceImpl implements ProductService {

  private final ProductRepository productRepository;

  public ProductServiceImpl(ProductRepository productRepository) {
    this.productRepository = productRepository;
  }

  @Override
  public List<Product> getAllProducts() {
    return productRepository.findAll();
  }

  @Override
  public Product createProduct(Product product) {
    product.setId(null); // --> paksa id null, repository bakalan generate id baru
    return productRepository.save(product);
  }

  @Override
  public Product updateProduct(Long id, Product updateProduct) {
    productRepository.findById(id)
            .orElseThrow(() -> new ProductNotFoundException("Product with Id "+ id + " not found"));
    updateProduct.setId(id);
    return productRepository.save(updateProduct);
  }

  @Override
  public Product patchProduct(Long id, Map<String, Object> updates) {

    Product current = productRepository.findById(id)
            .orElseThrow(() -> new ProductNotFoundException("Product with Id "+ id + " not found"));

    if(updates.containsKey("name")){
      current.setName(updates.get("name").toString());
    }

    if(updates.containsKey("price")){
      Object priceObj = updates.get("price");
      if(priceObj instanceof Number){
        current.setPrice(((Number) priceObj).longValue());
      }
    }
    return productRepository.save(current);
  }

  @Override
  public void deleteProduct(Long id) {
      productRepository.findById(id)
              .orElseThrow(() -> new ProductNotFoundException("Product with Id "+ id + " not found"));
      productRepository.delete(id);
  }
}
