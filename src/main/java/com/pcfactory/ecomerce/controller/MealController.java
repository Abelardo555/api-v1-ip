package com.pcfactory.ecomerce.controller;

import com.pcfactory.ecomerce.dto.Category;
import com.pcfactory.ecomerce.service.MealService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MealController {
    private final MealService mealService;

    @GetMapping("/categories")
    public Mono<List<Category>> getCategories() {
        return mealService.getCategories();
    }
}
