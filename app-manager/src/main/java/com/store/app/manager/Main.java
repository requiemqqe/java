package com.store.app.manager;


import com.github.javafaker.Faker;
import com.store.core.models.Clothing;
import com.store.core.models.Electronics;
import com.store.core.models.Product;
import com.store.order.processing.OrderProcessor;
import com.store.order.processing.exception.OrderException;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class Main {

    private static final Faker FAKER = new Faker();
    private static final int NUM_ORDERS = 10;

    public static void main(String[] args) {
        System.out.println("--- Система управління замовленнями (Модулі, Generics, Багатопоточність) ---");

        // 1. Створення та наповнення замовлень (Generics, JavaFaker)
        List<Product> products = new ArrayList<>();
        for (int i = 0; i < NUM_ORDERS; i++) {
            products.add(i % 2 == 0 ? Electronics.createFake(FAKER) : Clothing.createFake(FAKER));
        }

        // 2. Створення процесорів замовлень
        List<OrderProcessor<? extends Product>> processors = products.stream()
                .map(product -> {
                    try {
                        // Обробка виключення при створенні OrderProcessor
                        return new OrderProcessor<>(product);
                    } catch (OrderException e) {
                        System.err.println("Помилка при створенні процесора: " + e.getMessage());
                        return null;
                    }
                })
                .filter(p -> p != null)
                .collect(Collectors.toList());

        // 3. Багатопотокова обробка замовлень

        // Використання ExecutorService для управління потоками
        try (var executor = Executors.newFixedThreadPool(4)) {
            System.out.println("\nПочаток багатопотокової обробки (" + processors.size() + " замовлень)...");

            for (OrderProcessor<? extends Product> processor : processors) {

                // Використання лямбда-виразу для створення завдання
                Runnable task = () -> {
                    OrderProcessor.processOrder(processor); // Використання посилання на метод (Method Reference)
                };

                executor.submit(task);
            }

            executor.shutdown();
            executor.awaitTermination(5, TimeUnit.SECONDS);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // 4. Демонстрація лямбда-виразу для фільтрації

        long electronicsCount = products.stream()
                // Лямбда-вираз для фільтрації
                .filter(p -> p.getType().equals("Electronics"))
                .count();

        System.out.printf("\n--- Звіт ---%nКількість оброблених замовлень: %d%nКількість електроніки: %d%n",
                processors.size(), electronicsCount);
    }
}