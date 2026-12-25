package com.asifkamal.NewEcommerce.controller;

import com.asifkamal.NewEcommerce.model.Product;
import com.asifkamal.NewEcommerce.payload.ProductDTO;
import com.asifkamal.NewEcommerce.payload.ProductResponse;
import com.asifkamal.NewEcommerce.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ProductController {

    ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @PostMapping("/admin/categories/{categoryId}/product")
    public ResponseEntity<ProductDTO> createProduct(@RequestBody Product product, @PathVariable Long categoryId) {
        ProductDTO productDTO = productService.createProduct(product, categoryId);
        return ResponseEntity.status(HttpStatus.CREATED).body(productDTO);
    }

    @GetMapping("/public/products")
    public ResponseEntity<ProductResponse> getAllProducts() {
        ProductResponse productResponse = productService.getAllProducts();
        return ResponseEntity.status(HttpStatus.OK).body(productResponse);
    }

    @GetMapping("/public/categories/{categoryId}/products")
    public ResponseEntity<ProductResponse> getProductByCategoryId(@PathVariable Long categoryId) {
        ProductResponse productResponse = productService.searchByCategoryId(categoryId);
        return ResponseEntity.status(HttpStatus.OK).body(productResponse);
    }
}
