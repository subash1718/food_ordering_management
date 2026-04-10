package model;

import service.FoodItem;

public final class VegFood implements FoodItem {

    private String name;

    public VegFood(String name) {
        this.name = name;
    }

    @Override
    public String getDescription() {
        return "Veg Food: " + name;
    }
}