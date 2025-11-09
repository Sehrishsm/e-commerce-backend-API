package com.smgraphics.e_commerce_backend_API.Services;

import java.util.List;

import com.smgraphics.e_commerce_backend_API.Model.Category;



public interface CategoryService {
    Category createCategory(Category category);
    List<Category> getAllCategories();
}
