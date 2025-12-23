package com.example.recipeexplore.service;

import com.example.recipeexplore.dto.IngredientResponse;
import com.example.recipeexplore.dto.RecipeResponse;
import com.example.recipeexplore.exception.RecipeNotFoundException;
import com.example.recipeexplore.model.Ingredient;
import com.example.recipeexplore.model.Recipe;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class RecipeService {

    private final Map<Long, Recipe> recipes = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    /* ---------- Queries ---------- */

    public List<RecipeResponse> findAll() {
        return recipes.values()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    public RecipeResponse findById(Long id) {
        Recipe recipe = recipes.get(id);
        if (recipe == null) {
            throw new RecipeNotFoundException(id);
        }
        return toResponse(recipe);
    }

    /* ---------- Mutations ---------- */

    public RecipeResponse create(String name, String description) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Recipe name must not be empty");
        }

        Recipe recipe = new Recipe(
            idGenerator.incrementAndGet(),
            name,
            description,
            new ArrayList<>()
        );

        recipes.put(recipe.getId(), recipe);
        return toResponse(recipe);
    }

    public RecipeResponse addIngredient(
        Long recipeId,
        String name,
        double quantity,
        String unit
    ) {
        Recipe recipe = getRecipeOrThrow(recipeId);

        recipe.getIngredients().add(
            new Ingredient(name, quantity, unit)
        );

        return toResponse(recipe);
    }

    public boolean delete(Long id) {
        if (!recipes.containsKey(id)) {
            throw new RecipeNotFoundException(id);
        }
        recipes.remove(id);
        return true;
    }

    /* ---------- Helpers ---------- */

    private Recipe getRecipeOrThrow(Long id) {
        Recipe recipe = recipes.get(id);
        if (recipe == null) {
            throw new RecipeNotFoundException(id);
        }
        return recipe;
    }

    private RecipeResponse toResponse(Recipe recipe) {
        return new RecipeResponse(
            recipe.getId(),
            recipe.getName(),
            recipe.getDescription(),
            recipe.getIngredients()
                .stream()
                .map(i -> new IngredientResponse(
                    i.getName(),
                    i.getQuantity(),
                    i.getUnit()
                ))
                .toList()
        );
    }
}
