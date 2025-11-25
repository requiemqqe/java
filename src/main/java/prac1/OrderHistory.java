package prac1;

import java.util.ArrayList;
import java.util.List;

public class OrderHistory {
    private List<Order> orders = new ArrayList<>();

    public void addOrder(Order order) {
        orders.add(order);
    }

    public void showHistory() {
        if (orders.isEmpty()) {
            System.out.println("Історія порожня");
            return;
        }

        for (int i = 0; i < orders.size(); i++) {
            System.out.println("\nЗамовлення #" + (i+1));
            System.out.println(orders.get(i));
        }
    }
}
