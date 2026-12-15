package com.example.food.controller;

import com.example.food.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class FoodController {

    private final FoodService foodServiceDefault;
    private final FoodService foodServiceVeg;
    private final FoodService foodServiceNonVeg;
    private final FoodService foodServiceRecommendations;

    @Autowired
    FoodController(@Qualifier("nonVegFoodService") FoodService foodServiceNonVeg,
                   FoodService foodServiceDefault,
                   FoodService foodServiceVeg,
                   FoodService foodServiceRecommendations) {
        this.foodServiceNonVeg = foodServiceNonVeg;
        this.foodServiceDefault = foodServiceDefault;
        this.foodServiceRecommendations = foodServiceRecommendations;
        this.foodServiceVeg = foodServiceVeg;
    }

    @GetMapping("/food/default")
    Map<String, Object> displayDefault() {
        return foodServiceDefault.getFoodDetails();
    }
    @GetMapping("/food/veg")
    Map<String, Object> displayVeg() {
        return foodServiceVeg.getFoodDetails();
    }
    @GetMapping("/food/nonveg")
    Map<String, Object> displayNonVeg() {
        return foodServiceNonVeg.getFoodDetails();
    }
    @GetMapping("/food/recommendation")
    Map<String, Object> displayRecommendations() {
        return foodServiceRecommendations.getFoodDetails();
    }
}
