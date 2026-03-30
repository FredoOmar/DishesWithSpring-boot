package com.myrestaurant.deshes.service;

import com.myrestaurant.deshes.entity.Ingredients;
import com.myrestaurant.deshes.entity.StockValue;
import com.myrestaurant.deshes.entity.Unit;
import com.myrestaurant.deshes.repository.IngredientRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class IngredientService {

    private final IngredientRepository ingredientRepository;

    public IngredientService(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }


    public List<Ingredients> getAllIngredients() {
        return ingredientRepository.findAll();
    }


    public Optional<Ingredients> getIngredientById(Integer id) {
        return ingredientRepository.findById(id);
    }

    public StockValue getStockValue(Integer id, Instant temporal, Unit unit) {
        Ingredients ingredient = ingredientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ingredient.id=" + id + " is not found"));

        StockValue stockValue = ingredient.getStockValueAt(temporal);

        if (stockValue == null) {
            StockValue empty = new StockValue();
            empty.setQuantity(0.0);
            empty.setUnit(unit);
            return empty;
        }

        return stockValue;
    }
}