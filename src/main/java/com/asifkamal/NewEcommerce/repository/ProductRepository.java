package com.asifkamal.NewEcommerce.repository;

import com.asifkamal.NewEcommerce.model.Category;
import com.asifkamal.NewEcommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryOrderByPrice(Category category);
}
