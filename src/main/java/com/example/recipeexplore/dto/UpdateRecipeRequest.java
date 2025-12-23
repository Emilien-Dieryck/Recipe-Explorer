package com.example.recipeexplore.dto;

import lombok.Data;

@Data
public class UpdateRecipeRequest {
    private String name;
    private String description;
}