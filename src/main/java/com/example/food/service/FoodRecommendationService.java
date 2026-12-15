package com.example.food.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class FoodRecommendationService {
    private final FoodService foodService;

    @Autowired
    FoodRecommendationService(@Qualifier("nonVegFoodService") FoodService foodService) {
        this.foodService = foodService;
    }


    public Map<String, Object> getRecommendation() {
        return foodService.getFoodDetails();
    }
}
