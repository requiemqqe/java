package prac2;

// TransactionCSVReader.java

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class TransactionCSVReader {
    public List<Transaction> readTransactions(String filePath) {
        List<Transaction> transactions = new ArrayList<>();
        try {
            URL url = new URL(filePath);
            // Відкриття потоку для читання з URL
            try (BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream(), "UTF-8"))) {
                String line;
                // Пропускаємо перший рядок (заголовок), якщо він є
                br.readLine();

                while ((line = br.readLine()) != null) {
                    String[] values = line.split(",");

                    if (values.length >= 3) {
                        try {
                            Transaction transaction = new Transaction(
                                    values[0].trim(),
                                    Double.parseDouble(values[1].trim()),
                                    values[2].trim()
                            );
                            transactions.add(transaction);
                        } catch (NumberFormatException e) {
                            System.err.println("Пропуск рядка через помилку формату числа: " + line);
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Помилка читання файлу: " + e.getMessage());
        }
        return transactions;
    }
}
