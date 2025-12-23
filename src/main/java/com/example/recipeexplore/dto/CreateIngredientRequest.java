package com.example.recipeexplore.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateIngredientRequest {
    @NotBlank(message = "Ingredient name must not be blank")
    private String name;

    @Min(value = 0, message = "Quantity must be positive")
    private double quantity;

    private String unit;
}