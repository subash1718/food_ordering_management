package model;

import java.time.LocalDateTime;
import java.util.List;

public class Order {

    private int orderId;
    private List<MenuItem> items;
    private LocalDateTime orderTime;

    public Order(int orderId, List<MenuItem> items) {
        this.orderId = orderId;
        this.items = items;
        this.orderTime = LocalDateTime.now();
    }

    public int getOrderId() {
        return orderId;
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    @Override
    public String toString() {
        return "Order " + orderId + " at " + orderTime + " -> " + items;
    }
}