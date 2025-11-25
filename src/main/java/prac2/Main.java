package prac2;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // URL файлу з транзакціями
        String filePath = "https://informer.com.ua/dut/java/pr2.csv";

        // 1. Читання даних
        TransactionCSVReader csvReader = new TransactionCSVReader();
        List<Transaction> transactions = csvReader.readTransactions(filePath);

        if (transactions.isEmpty()) {
            System.out.println("Не вдалося завантажити транзакції або файл порожній.");
            return;
        }

        // 2. Ініціалізація аналізатора та генератора звітів
        TransactionAnalyzer analyzer = new TransactionAnalyzer(transactions);
        TransactionReportGenerator reportGenerator = new TransactionReportGenerator();

        // --- Основні задачі ---

        // Розрахунок загального балансу
        double totalBalance = analyzer.calculateTotalBalance();
        reportGenerator.printBalanceReport(totalBalance);

        // Підрахунок транзакцій за січень 2024
        String monthYear = "01-2024";
        int transactionsCount = analyzer.countTransactionsByMonth(monthYear);
        reportGenerator.printTransactionsCountByMonth(monthYear, transactionsCount);

        // 10 найбільших витрат
        List<Transaction> topExpenses = analyzer.findTopExpenses();
        reportGenerator.printTopExpensesReport(topExpenses);


        // --- Функціональні розширення ---

        String targetMonthYear = "12-2023"; // Місяць з даних прикладу

        System.out.println("\n--- Аналіз витрат за " + targetMonthYear + " ---");

        // Найбільша витрата за місяць
        analyzer.findMaxExpenseByMonth(targetMonthYear).ifPresentOrElse(
                t -> System.out.println("Найбільша витрата: " + t.getDescription() + " (" + String.format("%.2f", t.getAmount()) + ")"),
                () -> System.out.println("Найбільша витрата за " + targetMonthYear + " не знайдена.")
        );

        // Найменша витрата за місяць
        analyzer.findMinExpenseByMonth(targetMonthYear).ifPresentOrElse(
                t -> System.out.println("Найменша витрата: " + t.getDescription() + " (" + String.format("%.2f", t.getAmount()) + ")"),
                () -> System.out.println("Найменша витрата за " + targetMonthYear + " не знайдена.")
        );

        // Звіт з візуалізацією по категоріях (масштаб 1000.0)
        Map<String, Double> categorizedExpenses = analyzer.summarizeExpensesByCategory();
        reportGenerator.printCategorizedExpensesReport(categorizedExpenses, 1000.0);
    }
}