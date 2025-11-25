package prac1;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Категорії
        Category electronics = new Category(1, "Електроніка");
        Category smartphones = new Category(2, "Смартфони");
        Category accessories = new Category(3, "Аксесуари");

        // Товари
        List<Product> products = List.of(
                new Product(1, "Ноутбук", 19999.99, "Потужний ноутбук", electronics),
                new Product(2, "Смартфон", 12999.50, "Новий смартфон", smartphones),
                new Product(3, "Навушники", 2499.00, "Бездротові навушники", accessories)
        );

        Cart cart = new Cart();
        OrderHistory history = new OrderHistory();

        while (true) {
            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1 - Список товарів");
            System.out.println("2 - Додати товар");
            System.out.println("3 - Переглянути кошик");
            System.out.println("4 - Оформити замовлення");
            System.out.println("5 - Видалити товар з кошика");
            System.out.println("6 - Пошук товару");
            System.out.println("7 - Історія замовлень");
            System.out.println("0 - Вихід");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    products.forEach(System.out::println);
                    break;

                case 2:
                    System.out.print("ID товару: ");
                    int idAdd = scanner.nextInt();
                    products.stream().filter(p -> p.getId() == idAdd)
                            .findFirst().ifPresentOrElse(
                                    cart::addProduct,
                                    () -> System.out.println("Не знайдено")
                            );
                    break;

                case 3:
                    System.out.println(cart);
                    break;

                case 4:
                    if (cart.getProducts().isEmpty()) {
                        System.out.println("Кошик порожній!");
                    } else {
                        Order order = new Order(cart);
                        history.addOrder(order);
                        System.out.println("Замовлення оформлене:");
                        System.out.println(order);
                        cart.clear();
                    }
                    break;

                case 5:
                    System.out.print("ID товару для видалення: ");
                    int idDel = scanner.nextInt();
                    if (cart.removeById(idDel))
                        System.out.println("Видалено.");
                    else
                        System.out.println("Нема такого товару.");
                    break;

                case 6:
                    scanner.nextLine();
                    System.out.println("Пошук (1 - назва, 2 - категорія):");
                    int t = scanner.nextInt();
                    scanner.nextLine();

                    if (t == 1) {
                        System.out.print("Назва: ");
                        String name = scanner.nextLine().toLowerCase();
                        products.stream()
                                .filter(p -> p.getName().toLowerCase().contains(name))
                                .forEach(System.out::println);
                    } else if (t == 2) {
                        System.out.print("Категорія: ");
                        String cat = scanner.nextLine().toLowerCase();
                        products.stream()
                                .filter(p -> p.getCategory().getName().toLowerCase().contains(cat))
                                .forEach(System.out::println);
                    }
                    break;

                case 7:
                    history.showHistory();
                    break;

                case 0:
                    System.out.println("Вихід...");
                    return;

                default:
                    System.out.println("Невірний вибір");
            }
        }
    }
}
