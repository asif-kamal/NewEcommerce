package com.asifkamal.NewEcommerce.service;

import com.asifkamal.NewEcommerce.model.Product;
import com.asifkamal.NewEcommerce.payload.ProductDTO;

public interface ProductService {
    ProductDTO createProduct(Product product, Long categoryId);
}
