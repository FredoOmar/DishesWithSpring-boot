package com.myrestaurant.deshes.repository;

import com.myrestaurant.deshes.entity.Dish;
import com.myrestaurant.deshes.entity.Ingredients;

import java.util.List;
import java.util.Optional;

public interface DishRepository {
    List<Dish> findAll();
    Optional<Dish> findById(Integer id);
    Dish save(Dish dish);
}