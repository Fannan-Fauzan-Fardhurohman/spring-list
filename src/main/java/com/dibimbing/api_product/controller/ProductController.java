package com.dibimbing.api_product.controller;

import com.dibimbing.api_product.dto.WebResponse;
import com.dibimbing.api_product.model.Product;
import com.dibimbing.api_product.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping({"/api/v1/products","/products"})
public class ProductController {

  private final ProductService productService;

  public ProductController(ProductService productService) {
    this.productService = productService;
  }

  @GetMapping
  public ResponseEntity<WebResponse<List<Product>>> getAllProducts(){
    List<Product> products = productService.getAllProducts();
    WebResponse<List<Product>> response = WebResponse.<List<Product>>builder()
            .success(true)
            .message("Products retrieved successfully")
            .code(HttpStatus.OK.value())
            .data(products)
            .build();
    return ResponseEntity.ok(response);
  }

  @PostMapping
  public ResponseEntity<WebResponse<Product>> createProduct(@RequestBody Product product) {
    Product created = productService.createProduct(product);
    WebResponse<Product> response = WebResponse.<Product>builder()
            .success(true)
            .message("Product created successfully")
            .code(HttpStatus.CREATED.value())
            .data(created)
            .build();
      return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @PutMapping("/{id}")
  public ResponseEntity<WebResponse<Product>> updateProduct(@PathVariable Long id, @RequestBody Product product) {
    Product updated = productService.updateProduct(id, product);
    WebResponse<Product> response = WebResponse.<Product>builder()
            .success(true)
            .message("Product updated successfully")
            .code(HttpStatus.OK.value())
            .data(updated)
            .build();
    return ResponseEntity.ok(response);
  }

  @PatchMapping("/{id}")
  public ResponseEntity<WebResponse<Product>> patchProduct(@PathVariable Long id, @RequestBody Map<String, Object> product) {
    Product updated = productService.patchProduct(id, product);
    WebResponse<Product> response = WebResponse.<Product>builder()
            .success(true)
            .message("Product patch successfully")
            .code(HttpStatus.OK.value())
            .data(updated)
            .build();
    return ResponseEntity.ok(response);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<WebResponse<Void>> deleteProduct(@PathVariable Long id) {
    productService.deleteProduct(id);
    WebResponse<Void> response = WebResponse.<Void>builder()
            .success(true)
            .message("Product deleted successfully")
            .code(HttpStatus.OK.value())
            .data(null)
            .build();
    return ResponseEntity.ok(response);
  }

}
