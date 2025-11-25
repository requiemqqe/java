package prac2;

// TransactionAnalyzer.java

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class TransactionAnalyzer {
    private final List<Transaction> transactions;
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public TransactionAnalyzer(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    // Задача 2: Розрахунок загального балансу
    public double calculateTotalBalance() {
        double balance = 0;
        for (Transaction transaction : transactions) {
            balance += transaction.getAmount();
        }
        return balance;
    }

    // Задача 3: Підрахунок транзакцій за місяць
    public int countTransactionsByMonth(String monthYear) {
        int count = 0;
        for (Transaction transaction : transactions) {
            try {
                LocalDate date = LocalDate.parse(transaction.getDate(), dateFormatter);
                String transactionMonthYear = date.format(DateTimeFormatter.ofPattern("MM-yyyy"));

                if (transactionMonthYear.equals(monthYear)) {
                    count++;
                }
            } catch (Exception ignored) {
                // Ігноруємо транзакції з некоректною датою
            }
        }
        return count;
    }

    // Задача 5: Визначення 10 найбільших витрат
    public List<Transaction> findTopExpenses() {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0) // Вибірка лише витрат
                .sorted(Comparator.comparing(Transaction::getAmount)) // Сортування від найбільшої до найменшої (від найменшого від'ємного числа)
                .limit(10)
                .collect(Collectors.toList());
    }

    // Функціональне розширення: Найбільша витрата за місяць
    public Optional<Transaction> findMaxExpenseByMonth(String monthYear) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> {
                    try {
                        LocalDate date = LocalDate.parse(t.getDate(), dateFormatter);
                        return date.format(DateTimeFormatter.ofPattern("MM-yyyy")).equals(monthYear);
                    } catch (Exception e) {
                        return false;
                    }
                })
                .min(Comparator.comparing(Transaction::getAmount)); // Мінімальне від'ємне число = найбільша витрата
    }

    // Функціональне розширення: Найменша витрата за місяць
    public Optional<Transaction> findMinExpenseByMonth(String monthYear) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> {
                    try {
                        LocalDate date = LocalDate.parse(t.getDate(), dateFormatter);
                        return date.format(DateTimeFormatter.ofPattern("MM-yyyy")).equals(monthYear);
                    } catch (Exception e) {
                        return false;
                    }
                })
                .max(Comparator.comparing(Transaction::getAmount)); // Максимальне від'ємне число = найменша витрата
    }

    // Функціональне розширення: Групування витрат по категоріях
    public Map<String, Double> summarizeExpensesByCategory() {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .collect(Collectors.groupingBy(
                        Transaction::getDescription,
                        Collectors.summingDouble(Transaction::getAmount)
                ));
    }
}
