package com.dibimbing.api_product.repository;

import com.dibimbing.api_product.model.Product;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class InMemoryProductRepository implements ProductRepository {

  private final List<Product> products = new CopyOnWriteArrayList<>();

  public InMemoryProductRepository(){
      products.add(new Product(1L, "Laptop", 150000000L));
      products.add(new Product(2L, "Keyboard", 900000L));
  }

  @Override
  public List<Product> findAll() {
    return List.copyOf(products);
  }

  @Override
  public Optional<Product> findById(Long id) {
    return products.stream()
            .filter(p -> p.getId().equals(id))
            .findFirst();
  }

  @Override
  public Product save(Product product) {
    if(product.getId() == null){
      // generate id baru, dia bakalan ngambil yang terbesar dari list, lalu ditambah 1;
      long nextId = products.stream()
              .mapToLong(Product::getId)
              .max()
              .orElse(0L) + 1;
      product.setId(nextId);
      products.add(product);
      return product;
    }
    // cari product dengan id yang sama lalu replace (update)
    for (int i = 0; i< products.size(); i++){
      if(products.get(i).getId().equals(product.getId())){
        products.set(i, product);
        return product;
      }
    }

    // id sudah di set, tapi belum ada di list -> tambahkan sebagai product baru
    products.add(product);
    return product;
  }

  @Override
  public void delete(Long id) {
      products.removeIf(p -> p.getId().equals(id));
  }
}
