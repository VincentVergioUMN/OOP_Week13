package week13.vincent.id.ac.umn;

import model.Item;

import java.io.*;
import java.util.ArrayList;

public class FileUtil {

    public static void saveItems(ArrayList<Item> items) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("Items.txt"))) {
            for (Item i : items) {
                pw.println(i.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan Items.txt");
        }
    }

    public static void saveReport(ArrayList<String> reports) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("Report.txt"))) {
            for (String s : reports) {
                pw.println(s);
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan Report.txt");
        }
    }
}