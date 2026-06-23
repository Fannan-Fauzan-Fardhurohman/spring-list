package com.dibimbing.api_product.expception;

import com.dibimbing.api_product.dto.WebResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(ProductNotFoundException.class)
  public ResponseEntity<WebResponse<Void>> handleProductNotFoundException(ProductNotFoundException productNotFoundException){
    WebResponse<Void> response = WebResponse.<Void>builder()
            .success(false)
            .message(productNotFoundException.getMessage())
            .data(null)
            .code(HttpStatus.NOT_FOUND.value())
            .build();
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
  }
}
