package com.example.recipeexplore.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class RecipeResponse {
    private Long id;
    private String name;
    private String description;
    private List<IngredientResponse> ingredients;
}
