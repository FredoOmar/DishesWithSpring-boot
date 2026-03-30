package com.myrestaurant.deshes.repository;


import com.myrestaurant.deshes.entity.Ingredients;

import java.util.List;
import java.util.Optional;

public interface IngredientRepository {
    List<Ingredients> findAll();
    Optional<Ingredients> findById(Integer id);
}
