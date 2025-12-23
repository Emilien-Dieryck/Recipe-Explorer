package com.example.recipeexplore.controller;

import com.example.recipeexplore.dto.RecipeResponse;
import com.example.recipeexplore.service.RecipeService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class RecipeGraphQLController {

    private final RecipeService recipeService;

    public RecipeGraphQLController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    /* ---------- Queries ---------- */

    @QueryMapping
    public List<RecipeResponse> recipes() {
        return recipeService.findAll();
    }

    @QueryMapping
    public RecipeResponse recipeById(@Argument Long id) {
        return recipeService.findById(id);
    }

    /* ---------- Mutations ---------- */

    @MutationMapping
    public RecipeResponse createRecipe(
        @Argument String name,
        @Argument String description
    ) {
        return recipeService.create(name, description);
    }

    @MutationMapping
    public RecipeResponse addIngredient(
        @Argument Long recipeId,
        @Argument String name,
        @Argument double quantity,
        @Argument String unit
    ) {
        return recipeService.addIngredient(recipeId, name, quantity, unit);
    }

    @MutationMapping
    public Boolean deleteRecipe(@Argument Long id) {
        return recipeService.delete(id);
    }
}
