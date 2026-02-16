package com.davidwerfelmann.recipe_manager.domain;

public class Recipe {
    private int id;
    private String name;

    public Recipe (String name) {
        this.name = name;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return this.id + " - " + this.name;
    }
}
