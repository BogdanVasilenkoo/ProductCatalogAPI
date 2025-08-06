package com.example.productcatalogapi.Dto;

import lombok.Data;

@Data
public class ProductDto {
    private String name;
    private String description;
    private Double price;
    private Integer inStock;
    private Integer category_id;
}
