package com.example.productcatalogapi.Controller;

import com.example.productcatalogapi.Dto.CategoryDto;
import com.example.productcatalogapi.Model.Category;
import com.example.productcatalogapi.Service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<Category> getCategories() {
        return categoryService.getCategories();
    }

    @PostMapping
    public void addCategory(@RequestBody CategoryDto category) {

        categoryService.addCategory(category);
    }
}
