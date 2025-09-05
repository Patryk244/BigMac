package com.kodilla.patterns.builder.bigmac;

import java.util.ArrayList;
import java.util.List;

public class Bigmac {
    private final String bun;
    private final String sauce;
    private List<String> ingredients = new ArrayList<>();
    public static class BigmacBuilder {
        private String bun;
        private String sauce;
        private List<String> ingredients = new ArrayList<>();

        public BigmacBuilder bun(String bun) {
            this.bun = bun;
            return this;
        }

        public BigmacBuilder sauce(String sauce) {
            this.sauce = sauce;
            return this;
        }

        public BigmacBuilder ingredients(String ingredient) {
            this.ingredients.add(ingredient);
            return this;
        }

        public Bigmac build() {
            return new Bigmac(bun, sauce, ingredients);
        }
    }

    private Bigmac(final String bun, final String sauce, final List<String> ingredients) {
        this.bun = bun;
        this.sauce = sauce;
        this.ingredients = new ArrayList<>(ingredients);
    }

    public String getBun() {
        return bun;
    }

    public String getSauce() {
        return sauce;
    }

    public List<String> getIngredients() {
        return ingredients;
    }
    @Override
    public String toString() {
        return  "Bigmac{" + "bun= " + bun + ", sauce= " + sauce  + ", ingredients= " + ingredients + '}';
    }
}