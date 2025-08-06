package com.example.productcatalogapi.Service;

import com.example.productcatalogapi.Dto.CategoryDto;
import com.example.productcatalogapi.Exception.CategoryAlreadyExist;
import com.example.productcatalogapi.Model.Category;
import com.example.productcatalogapi.Repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getCategories() {
        return categoryRepository.findAll();
    }

    public void addCategory(CategoryDto category) {
        Optional<Category> foundCategory = categoryRepository.findByName(category.getName());
        if (foundCategory.isPresent()) {
            throw new CategoryAlreadyExist("Can't create new category: Category with name " + category.getName() + " already exists");
        }
        Category categoryNew = new Category();
        categoryNew.setName(category.getName());
        categoryNew.setDescription(category.getDescription());
        categoryRepository.save(categoryNew);
    }
}
