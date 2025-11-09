package com.smgraphics.e_commerce_backend_API.Services;

import org.springframework.stereotype.Service;

import com.smgraphics.e_commerce_backend_API.Model.Product;
import com.smgraphics.e_commerce_backend_API.Repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

}