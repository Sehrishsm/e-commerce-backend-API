package com.smgraphics.e_commerce_backend_API.Repository;
import com.smgraphics.e_commerce_backend_API.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}