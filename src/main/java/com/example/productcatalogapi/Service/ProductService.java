package com.example.productcatalogapi.Service;

import com.example.productcatalogapi.Dto.ProductDto;
import com.example.productcatalogapi.Exception.ProductNotFoundException;
import com.example.productcatalogapi.Model.Category;
import com.example.productcatalogapi.Model.Product;
import com.example.productcatalogapi.Repository.CategoryRepository;
import com.example.productcatalogapi.Repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Product> GetFilteredProducts(String category, double minPrice, double maxPrice) {
        return productRepository.getFilteredProducts(category, minPrice, maxPrice);
    }

    public List<Product> GetAllProducts(double minPrice, double maxPrice) {
        return productRepository.getAllProducts(minPrice, maxPrice);
    }

    @Transactional
    public Product addProduct(ProductDto productDto) {
        Optional<Product> foundProduct = productRepository.findByName(productDto.getName());
        if (foundProduct.isPresent())
            throw new IllegalStateException("Product with name " + productDto.getName() + " already exists");

        Category foundcategory = categoryRepository.findById(productDto.getCategory_id())
                .orElseThrow(() -> new IllegalStateException("Category not found"));

        Product product = new Product();
        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setCategory(foundcategory);
        product.setPrice(productDto.getPrice());
        product.setInStock(productDto.getInStock());
        return productRepository.save(product);
    }

    @Transactional
    public void updateProduct(int id, ProductDto productDto) {
        Product foundProduct = productRepository.findById((long)id)
                .orElseThrow(() -> new ProductNotFoundException("Product with id " + id + " does not exist"));


        if (productDto.getName() != null && !foundProduct.getName().equals(productDto.getName())) {
            if (productRepository.findByName(productDto.getName()).isEmpty()) {
                foundProduct.setName(productDto.getName());
            }
        }

        if((productDto.getDescription() != null && !productDto.getDescription().equals(foundProduct.getDescription()))
                ||(productDto.getDescription() == null && foundProduct.getDescription() != null)) {
            foundProduct.setDescription(productDto.getDescription());
        }

        if (productDto.getPrice() > 0 && productDto.getPrice() != foundProduct.getPrice())
            foundProduct.setPrice(productDto.getPrice());


        if (foundProduct.getCategory().getId() != productDto.getCategory_id()) {
            Category category = categoryRepository.findById(productDto.getCategory_id())
                            .orElseThrow(() -> new IllegalStateException("Category not found"));
            foundProduct.setCategory(category);
        }

        productRepository.save(foundProduct);
    }

    public void deleteProduct(Long id) {
        Optional<Product> foundProduct = productRepository.findById(id);
        if (foundProduct.isEmpty()) {
            throw new ProductNotFoundException("Product with id " + id + " does not exist");
        }
        productRepository.deleteById(id);
    }
}
