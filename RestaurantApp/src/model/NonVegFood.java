package model;

public final class NonVegFood implements FoodItem {

    private String name;

    public NonVegFood(String name) {
        this.name = name;
    }

    @Override
    public String getDescription() {
        return "Non-Veg Food: " + name;
    }
}