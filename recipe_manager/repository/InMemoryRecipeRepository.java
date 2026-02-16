package com.davidwerfelmann.recipe_manager.repository;

import com.davidwerfelmann.recipe_manager.domain.Recipe;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryRecipeRepository {
    private Map<Integer, Recipe> recipes = new LinkedHashMap<>();
    private int nextId = 1;

    public Recipe saveRecipe(Recipe recipe) {
        if (recipe.getId() == 0) {
            recipe.setId(nextId);
            nextId++;
        }
        recipes.put(recipe.getId(), recipe);

        return recipe;
    }

    public List<Recipe> findAll() {
        return new ArrayList<>(recipes.values());
    }

    public Optional<Recipe> findRecipeById(int id) {
        return Optional.ofNullable(recipes.get(id));
    }

}
