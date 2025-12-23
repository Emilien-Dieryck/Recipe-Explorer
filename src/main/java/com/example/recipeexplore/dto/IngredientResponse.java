package com.example.recipeexplore.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class IngredientResponse {
    private String name;
    private double quantity;
    private String unit;
}
