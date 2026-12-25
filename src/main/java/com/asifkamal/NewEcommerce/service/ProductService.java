package com.asifkamal.NewEcommerce.service;

import com.asifkamal.NewEcommerce.model.Product;
import com.asifkamal.NewEcommerce.payload.ProductDTO;
import com.asifkamal.NewEcommerce.payload.ProductResponse;

public interface ProductService {
    ProductDTO createProduct(Product product, Long categoryId);

    ProductResponse getAllProducts();

    ProductResponse searchByCategoryId(Long categoryId);
}
