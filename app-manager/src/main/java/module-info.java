module app.manager {
    requires java.base;

    requires core.models;       // Потрібні моделі (Product, Clothing, Electronics)
    requires order.processing;  // Потрібен процесор (OrderProcessor)
    requires javafaker;
    requires java.sql;
}