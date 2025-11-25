module core.models {
    // Lombok потрібен тільки для компіляції
    requires static lombok;

    // JavaFaker потрібен для створення фейкових об'єктів
    requires javafaker;
    requires java.sql;

    // Експортуємо пакет, щоб інші модулі (order.processing, app.manager) могли ним користуватися
    exports com.store.core.models;
}