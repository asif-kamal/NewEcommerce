package com.asifkamal.NewEcommerce.service;

import com.asifkamal.NewEcommerce.exception.ResourceNotFoundException;
import com.asifkamal.NewEcommerce.model.Category;
import com.asifkamal.NewEcommerce.model.Product;
import com.asifkamal.NewEcommerce.payload.ProductDTO;
import com.asifkamal.NewEcommerce.repository.CategoryRepository;
import com.asifkamal.NewEcommerce.repository.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository,
                              ModelMapper modelMapper) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public ProductDTO createProduct(Product product, Long categoryId) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException(
                "Category", "categoryId", categoryId
        ));
        product.setImage("default.png");
        product.setCategory(category);
        double salePrice = product.getPrice() - ((product.getDiscount()/100) * product.getPrice());
        product.setSalePrice(salePrice);
        Product savedProduct = productRepository.save(product);
        return modelMapper.map(savedProduct, ProductDTO.class);
    }
}
