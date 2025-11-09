package com.smgraphics.e_commerce_backend_API.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smgraphics.e_commerce_backend_API.Model.Category;



public interface CategoryRepository extends JpaRepository<Category, Long> {
    
}
