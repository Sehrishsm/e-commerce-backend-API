package com.smgraphics.e_commerce_backend_API.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smgraphics.e_commerce_backend_API.Model.Category;
import com.smgraphics.e_commerce_backend_API.Services.CategoryService;

import java.util.List;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService){
        this.categoryService = categoryService;
    }

      @PostMapping
    public Category createCategory(@RequestBody Category category){
        return categoryService.createCategory(category);
    }
     @GetMapping
    public List<Category> getAllCategories(){
        return categoryService.getAllCategories();
    }
}
