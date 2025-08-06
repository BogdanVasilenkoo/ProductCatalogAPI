package com.example.productcatalogapi.Controller;

import com.example.productcatalogapi.Dto.ProductDto;
import com.example.productcatalogapi.Model.Product;
import com.example.productcatalogapi.Service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getProducts(
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "0") double minPrice,
            @RequestParam(defaultValue = "1.7976931348623157E308") double maxPrice) {
        if (category != null) {
            return productService.GetFilteredProducts(category, minPrice, maxPrice);
        } else {
            return productService.GetAllProducts(minPrice, maxPrice);
        }
    }

    @PostMapping
    public Product addProduct(@RequestBody ProductDto productDto) {
        return productService.addProduct(productDto);
    }

    @PutMapping(path = "{id}")
    public ResponseEntity<Void> updateProduct(@PathVariable int id, @RequestBody ProductDto productDto) {
        productService.updateProduct(id, productDto);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping(path = "{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

}
