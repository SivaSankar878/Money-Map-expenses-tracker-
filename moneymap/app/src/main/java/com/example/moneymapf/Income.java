package com.example.moneymapf;

// Income.java
public class Income {
    private int id;
    private final String source;
    private final double amount;

    public Income(int id, String source, double amount) {
        this.id = id;
        this.source = source;
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public String getSource() {
        return source;
    }

    public double getAmount() {
        return amount;
    }
}