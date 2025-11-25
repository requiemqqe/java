module order.processing {
    requires java.base;
    requires core.models; // Дозволяє використовувати класи з core.models

    exports com.store.order.processing;
    exports com.store.order.processing.exception;
}