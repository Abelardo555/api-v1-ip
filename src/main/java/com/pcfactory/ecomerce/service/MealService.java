package com.pcfactory.ecomerce.service;

import com.pcfactory.ecomerce.dto.Category;
import com.pcfactory.ecomerce.dto.CategoryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MealService {
    private final WebClient mealDbWebClient;

    public Mono<List<Category>> getCategories() {

        return mealDbWebClient
                .get()
                .uri("/categories.php")
                .retrieve()
                .bodyToMono(CategoryResponse.class)
                .map(CategoryResponse::getCategories);
    }
}
