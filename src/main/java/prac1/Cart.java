package prac1;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public boolean removeById(int id) {
        return products.removeIf(p -> p.getId() == id);
    }

    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public void clear() {
        products.clear();
    }

    public double getTotalPrice() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }

    @Override
    public String toString() {
        if (products.isEmpty()) return "Кошик порожній.";

        StringBuilder sb = new StringBuilder("Кошик містить:\n");
        for (Product p : products) sb.append(p).append("\n");

        sb.append("Загальна вартість: ").append(getTotalPrice());

        return sb.toString();
    }
}