import java.io.*;
import java.util.*;

public class ExpenseDataHandler {

    private static final String FILE_NAME = "expenses.csv";

    // Save a new expense
    public static void saveExpense(String username, String date, String title, String amount, String proof, String status) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(username + "," + date + "," + title + "," + amount + "," + proof + "," + status);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load expenses for a specific user (or all users for admin)
    public static List<String[]> loadExpenses(String username, boolean isAdmin) {
        List<String[]> expenses = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) return expenses;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 6) {
                    if (isAdmin || data[0].equals(username)) {
                        expenses.add(data);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return expenses;
    }

    // Update status (approve/reject)
    public static void updateExpenseStatus(String username, String date, String title, String newStatus) {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        List<String> allLines = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 6 && data[0].equals(username) && data[1].equals(date) && data[2].equals(title)) {
                    line = username + "," + data[1] + "," + data[2] + "," + data[3] + "," + data[4] + "," + newStatus;
                }
                allLines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (String l : allLines) pw.println(l);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
