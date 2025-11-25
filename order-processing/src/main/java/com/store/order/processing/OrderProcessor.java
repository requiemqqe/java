package com.store.order.processing;

import com.store.core.models.Product;
import com.store.order.processing.exception.OrderException;

// Обмеження узагальнення: <T extends Product>
public class OrderProcessor<T extends Product> {
    private final T product;

    public OrderProcessor(T product) throws OrderException {
        if (product == null) {
            // Обробка виключень, специфічних для узагальнень
            throw new OrderException("Неможливо обробити замовлення: товар має бути визначений.");
        }
        this.product = product;
    }

    public void process() {
        // Логіка обробки замовлення
        System.out.printf("[%s] Обробка замовлення №%s. Товар: %s (Ціна: %.2f)%n",
                Thread.currentThread().getName(), product.getId(), product.getName(), product.getPrice());
    }

    // Статичний метод для демонстрації посилання на метод (Method Reference)
    public static <P extends Product> void processOrder(OrderProcessor<P> processor) {
        processor.process();
    }
}