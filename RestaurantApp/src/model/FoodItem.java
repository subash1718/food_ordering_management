package model;

public sealed interface FoodItem permits VegFood, NonVegFood {
    String getDescription();
}