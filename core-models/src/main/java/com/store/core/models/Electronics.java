package com.store.core.models;

import lombok.Builder;
import com.github.javafaker.Faker;

public class Electronics extends Product {
    private final String brand;

    @Builder // Патерн Builder за допомогою Lombok
    public Electronics(String id, String name, double price, String brand) {
        super(id, name, price);
        this.brand = brand;
    }

    @Override
    public String getType() {
        return "Electronics";
    }

    // Статичний метод для створення замовлення за допомогою JavaFaker
    public static Electronics createFake(Faker faker) {
        return Electronics.builder()
                .id(faker.idNumber().valid())
                .name(faker.commerce().productName())
                .price(faker.number().randomDouble(2, 50, 1500))
                .brand(faker.company().name())
                .build();
    }
}