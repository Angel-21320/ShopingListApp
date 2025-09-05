package com.example.shoppinglistapp;

public class ShoppingItem {
    private String name;
    private int qty;
    private boolean done;

    public ShoppingItem(String name, int qty) {
        this.name = name;
        this.qty = qty;
        this.done = false;
    }
    public String getName() { return name; }
    public int getQty() { return qty; }
    public boolean isDone() { return done; }
    public void setDone(boolean done) { this.done = done; }
}
