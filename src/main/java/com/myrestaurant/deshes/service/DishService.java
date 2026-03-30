package com.myrestaurant.deshes.service;

import com.myrestaurant.deshes.entity.Dish;
import com.myrestaurant.deshes.entity.DishIngredient;
import com.myrestaurant.deshes.entity.Ingredients;
import com.myrestaurant.deshes.repository.DishRepository;
import com.myrestaurant.deshes.repository.IngredientRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
@Service
public class DishService {

    private final DishRepository dishRepository;
    private final IngredientRepository ingredientRepository;

    public DishService(DishRepository dishRepository, IngredientRepository ingredientRepository) {
        this.dishRepository = dishRepository;
        this.ingredientRepository = ingredientRepository;
    }


    public List<Dish> getAllDishes() {
        return dishRepository.findAll();
    }

    public Optional<Dish> getDishById(Integer id) {
        return dishRepository.findById(id);
    }


    public Dish updateDishIngredients(Integer dishId, List<Ingredients> requestBody, boolean associate) {
        Dish dish = dishRepository.findById(dishId)
                .orElseThrow(() -> new IllegalArgumentException("Dish.id=" + dishId + " is not found"));

        List<DishIngredient> currentIngredients = new ArrayList<>(
                dish.getDishIngredients() != null ? dish.getDishIngredients() : new ArrayList<>()
        );

        for (Ingredients reqIngredient : requestBody) {

            Optional<Ingredients> dbIngredientOpt = ingredientRepository.findById(reqIngredient.getId());
            if (dbIngredientOpt.isEmpty()) {

                continue;
            }
            Ingredients dbIngredient = dbIngredientOpt.get();

            if (associate) {

                boolean alreadyPresent = currentIngredients.stream()
                        .anyMatch(di -> di.getIngredient().getId().equals(dbIngredient.getId()));
                if (!alreadyPresent) {
                    DishIngredient newDishIngredient = new DishIngredient(dish, dbIngredient, null, null);
                    currentIngredients.add(newDishIngredient);
                }
            } else {

                currentIngredients.removeIf(di -> di.getIngredient().getId().equals(dbIngredient.getId()));
            }
        }

        dish.setDishIngredients(currentIngredients);
        return dishRepository.save(dish);
    }
}