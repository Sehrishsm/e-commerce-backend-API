package com.smgraphics.e_commerce_backend_API.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.smgraphics.e_commerce_backend_API.Model.Category;
import com.smgraphics.e_commerce_backend_API.Repository.CategoryRepository;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository){
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}
