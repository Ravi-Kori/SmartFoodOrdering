package com.example.food.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@Primary
public class VegFoodService implements FoodService{

    @Override
    public Map<String, Object> getFoodDetails() {
        return Map.of(
                "foodType", "Vegetarian",
                "foodName", "Paneer Butter Masala",
                "price", 220,
                "availability", "Available"
        );
    }
}
