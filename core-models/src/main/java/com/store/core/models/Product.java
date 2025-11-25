package com.store.core.models;

import lombok.Getter;

@Getter
public abstract class Product {
    protected final String id;
    protected final String name;
    protected final double price;

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Абстрактний метод для демонстрації поліморфізму
    public abstract String getType();
}