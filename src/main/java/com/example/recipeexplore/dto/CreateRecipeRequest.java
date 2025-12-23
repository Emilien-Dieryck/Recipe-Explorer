package com.example.recipeexplore.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateRecipeRequest {
    @NotBlank(message = "Recipe name must not be blank")
    private String name;
    private String description;
}
