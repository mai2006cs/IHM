package bookstore.utils;

import bookstore.model.Book;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FileManager {

    private static final String ORDER_FILE = "orders.txt";

    public static void saveOrder(String customerName, String phone, String address, List<Book> cart, double total) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ORDER_FILE, true))) {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
            String now = dtf.format(LocalDateTime.now());

            writer.write("--------------------------------------------------");
            writer.newLine();
            writer.write("ORDER DATE: " + now);
            writer.newLine();
            writer.write("CUSTOMER: " + customerName + " | PHONE: " + phone);
            writer.newLine();
            writer.write("ADDRESS: " + address);
            writer.newLine();
            writer.write("ITEMS:");
            writer.newLine();

            for (Book b : cart) {
                writer.write(" - " + b.getTitle() + " (" + b.getPrice() + " DA)");
                writer.newLine();
            }

            writer.write("TOTAL PAID: " + total + " DA");
            writer.newLine();
            writer.write("--------------------------------------------------");
            writer.newLine();
            writer.newLine();

            System.out.println("Order saved successfully to " + ORDER_FILE);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
