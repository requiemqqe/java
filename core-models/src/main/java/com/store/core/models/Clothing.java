package com.store.core.models;

import lombok.Builder;
import com.github.javafaker.Faker;

public class Clothing extends Product {
    private final String size;

    @Builder // Патерн Builder за допомогою Lombok
    public Clothing(String id, String name, double price, String size) {
        super(id, name, price);
        this.size = size;
    }

    @Override
    public String getType() {
        return "Clothing";
    }

    // Статичний метод для створення замовлення за допомогою JavaFaker
    public static Clothing createFake(Faker faker) {
        return Clothing.builder()
                .id(faker.idNumber().valid())
                .name(faker.commerce().productName())
                .price(faker.number().randomDouble(2, 10, 200))
                .size(faker.options().option("S", "M", "L", "XL"))
                .build();
    }
}