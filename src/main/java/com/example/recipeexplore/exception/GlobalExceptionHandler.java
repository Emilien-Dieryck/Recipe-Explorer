package com.example.recipeexplore.exception;

import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import org.springframework.graphql.data.method.annotation.GraphQlExceptionHandler;
import org.springframework.stereotype.Controller;

@Controller
public class GlobalExceptionHandler {

    @GraphQlExceptionHandler(RecipeNotFoundException.class)
    public GraphQLError handleRecipeNotFound(RecipeNotFoundException ex) {
        return GraphqlErrorBuilder.newError()
            .message(ex.getMessage())
            .build();
    }

    @GraphQlExceptionHandler(IllegalArgumentException.class)
    public GraphQLError handleIllegalArgument(IllegalArgumentException ex) {
        return GraphqlErrorBuilder.newError()
            .message(ex.getMessage())
            .build();
    }
}
