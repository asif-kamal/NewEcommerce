package com.asifkamal.NewEcommerce.repository;

import com.asifkamal.NewEcommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
