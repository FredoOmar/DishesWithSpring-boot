package com.myrestaurant.deshes.controller;

import com.myrestaurant.deshes.entity.Dish;
import com.myrestaurant.deshes.entity.Ingredients;
import com.myrestaurant.deshes.service.DishService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/dishes")
public class DishController {

    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping
    public ResponseEntity<List<Dish>> getAllDishes() {
        List<Dish> dishes = dishService.getAllDishes();
        return ResponseEntity.ok(dishes);
    }

    @PutMapping("/{id}/ingredients")
    public ResponseEntity<?> updateDishIngredients(
            @PathVariable Integer id,
            @RequestBody(required = false) List<Ingredients> ingredients,
            @RequestParam(defaultValue = "associate") String action
    ) {
        // Validate request body
        if (ingredients == null) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Request body is mandatory and must contain a list of ingredients.");
        }

        boolean associate = !action.equalsIgnoreCase("dissociate");

        try {
            Dish updatedDish = dishService.updateDishIngredients(id, ingredients, associate);
            return ResponseEntity.ok(updatedDish);
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Dish.id=" + id + " is not found");
        }
    }
}