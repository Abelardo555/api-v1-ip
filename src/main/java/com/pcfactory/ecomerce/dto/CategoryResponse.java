package com.pcfactory.ecomerce.dto;


import lombok.Data;

import java.util.List;

@Data
public class CategoryResponse {
    private List<Category> categories;
}
