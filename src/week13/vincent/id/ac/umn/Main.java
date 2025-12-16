package week13.vincent.id.ac.umn;

import model.*;
import service.CashierService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CashierService cashier = new CashierService();
        boolean running = true;

        while (running) {
            System.out.println("\n=== KASIR FESTIVAL DRAMA ===");
            System.out.println("1. Tambah Barang");
            System.out.println("2. Lihat Barang");
            System.out.println("3. Edit Stok Barang");
            System.out.println("4. Hapus Barang");
            System.out.println("5. Cari Barang");
            System.out.println("6. Beli Barang");
            System.out.println("7. Cetak Laporan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            try {
                int choice = sc.nextInt();
                sc.nextLine(); // clear buffer

                switch (choice) {
                    case 1 -> {
                        System.out.print("Jenis (1.Ticket / 2.Merch / 3.Recording): ");
                        int type = sc.nextInt();
                        sc.nextLine();

                        System.out.print("ID: ");
                        String id = sc.nextLine();

                        System.out.print("Nama: ");
                        String name = sc.nextLine();

                        System.out.print("Harga: ");
                        double price = sc.nextDouble();

                        System.out.print("Stok: ");
                        int stock = sc.nextInt();

                        Item item; // UPCASTING
                        if (type == 1)
                            item = new Ticket(id, name, price, stock);
                        else if (type == 2)
                            item = new Merchandise(id, name, price, stock);
                        else
                            item = new Recording(id, name, price, stock);

                        cashier.addItem(item);
                        System.out.println("Barang berhasil ditambahkan!");
                    }

                    case 2 -> cashier.showItems();

                    case 3 -> {
                        System.out.print("Nama barang: ");
                        sc.nextLine();
                        String name = sc.nextLine();

                        System.out.print("Stok baru: ");
                        int stock = sc.nextInt();

                        cashier.updateStock(name, stock);
                        System.out.println("Stok berhasil diupdate!");
                    }

                    case 4 -> {
                        System.out.print("Nama barang: ");
                        sc.nextLine();
                        String name = sc.nextLine();
                        cashier.deleteItem(name);
                        System.out.println("Barang dihapus!");
                    }

                    case 5 -> {
                        System.out.print("Cari nama/kategori: ");
                        sc.nextLine();
                        String key = sc.nextLine();
                        cashier.search(key);
                    }

                    case 6 -> {
                        System.out.print("Nama barang: ");
                        sc.nextLine();
                        String name = sc.nextLine();

                        System.out.print("Jumlah: ");
                        int qty = sc.nextInt();

                        cashier.buyItem(name, qty);
                    }

                    case 7 -> {
                        cashier.generateReport();
                        System.out.println("Report.txt berhasil dibuat!");
                    }

                    case 0 -> {
                        running = false;
                        System.out.println("Terima kasih!");
                    }

                    default -> System.out.println("Menu tidak valid!");
                }
            } catch (Exception e) {
                System.out.println("Input salah! Masukkan angka.");
                sc.nextLine(); // clear error buffer
            }
        }
    }
}