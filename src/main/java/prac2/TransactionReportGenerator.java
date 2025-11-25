package prac2;

// TransactionReportGenerator.java

import java.util.List;
import java.util.Map;

public class TransactionReportGenerator {

    // Виведення балансу
    public void printBalanceReport(double totalBalance) {
        System.out.println("--- ОСНОВНИЙ ЗВІТ ---");
        System.out.println("Загальний баланс: " + String.format("%.2f", totalBalance));
    }

    // Звіт по транзакціях за місяць
    public void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }

    // Виведення 10 найбільших витрат
    public void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("\n--- 10 найбільших витрат ---");
        for (int i = 0; i < topExpenses.size(); i++) {
            Transaction expense = topExpenses.get(i);
            // Виводимо суму по модулю, щоб це виглядало як витрата
            System.out.printf("%d. %-20s: %.2f\n", i + 1, expense.getDescription(), Math.abs(expense.getAmount()));
        }
    }

    // Функціональне розширення: Звіт з візуалізацією по категоріях
    public void printCategorizedExpensesReport(Map<String, Double> expensesByCategory, double scaleUnit) {
        System.out.println("\n--- ЗВІТ: Витрати за категоріями (Візуалізація) ---");
        System.out.println("Масштаб: 1 зірочка (*) = " + (int) scaleUnit + " грн. (Витрати округлені)");

        // Сортуємо для кращої читабельності
        expensesByCategory.entrySet().stream()
                .sorted(Map.Entry.comparingByValue()) // Сортування від найбільшої витрати (найменше від'ємне число)
                .forEach(entry -> {
                    String category = entry.getKey();
                    double expenseAmount = Math.abs(entry.getValue());

                    int numStars = (int) Math.round(expenseAmount / scaleUnit);
                    String visualization = "*".repeat(numStars);

                    System.out.printf("%-20s | %s (%.2f)\n", category, visualization, entry.getValue());
                });
    }
}
