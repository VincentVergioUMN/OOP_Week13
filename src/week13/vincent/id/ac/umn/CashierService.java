package week13.vincent.id.ac.umn;

import model.*;
import util.FileUtil;

import java.time.LocalDate;
import java.util.*;

public class CashierService implements Discountable {

    private ArrayList<Item> items = new ArrayList<>();
    private ArrayList<String> transactions = new ArrayList<>();

    // CREATE
    public void addItem(Item item) {
        items.add(item); // UPCASTING
    }

    // READ
    public void showItems() {
        for (Item i : items) {
            System.out.println(i.getDetail());
        }
        FileUtil.saveItems(items);
    }

    // UPDATE
    public void updateStock(String name, int newStock) {
        for (Item i : items) {
            if (i.getName().equalsIgnoreCase(name)) {
                i.stock = newStock;
            }
        }
    }

    // DELETE
    public void deleteItem(String name) {
        items.removeIf(i -> i.getName().equalsIgnoreCase(name));
    }

    // SEARCH
    public void search(String keyword) {
        for (Item i : items) {
            if (i.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                i.getCategory().equalsIgnoreCase(keyword)) {
                System.out.println(i.getDetail());
            }
        }
    }

    // TRANSACTION
    public void buyItem(String name, int qty) {
        try {
            for (Item i : items) {
                if (i.getName().equalsIgnoreCase(name)) {
                    i.reduceStock(qty);
                    double total = i.getPrice() * qty;
                    transactions.add(name + " x" + qty + " = Rp" + total);
                    return;
                }
            }
            throw new Exception("Barang tidak ditemukan!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // DISCOUNT
    @Override
    public double applyDiscount(double total, int totalItem) {
        if (totalItem > 3) {
            total *= 0.9;
        }

        LocalDate now = LocalDate.now();
        if (now.getDayOfMonth() == now.getMonthValue()) {
            double random = 0.05 + (Math.random() * 0.15);
            total -= total * random;
        }
        return total;
    }

    // REPORT
    public void generateReport() {
        FileUtil.saveReport(transactions);
    }
}