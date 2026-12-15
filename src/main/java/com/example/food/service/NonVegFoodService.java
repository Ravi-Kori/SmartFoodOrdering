package com.example.food.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@Lazy
public class NonVegFoodService implements FoodService{
    @Override
    public Map<String, Object> getFoodDetails() {
        return Map.of(
                "foodType", "Non-Vegetarian",
                "foodName", "Chicken Biryani",
                "price", 280,
                "availability", "Available"
        );
    }
}
