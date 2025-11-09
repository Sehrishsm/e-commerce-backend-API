package com.smgraphics.e_commerce_backend_API.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smgraphics.e_commerce_backend_API.Model.Product;
import com.smgraphics.e_commerce_backend_API.Services.ProductService;


@RestController
@RequestMapping("/api/products")
public class ProductController {
      
    private final ProductService productServices;

    public ProductController(ProductService productServices){
        this.productServices = productServices;
    }

    // get all products

    @GetMapping
    public List<Product> getAllProducts(){
        return productServices.getAllProducts();
    }

    @PostMapping
    public Product saveProduct(@RequestBody Product product){
        return productServices.saveProduct(product);
    }
}
