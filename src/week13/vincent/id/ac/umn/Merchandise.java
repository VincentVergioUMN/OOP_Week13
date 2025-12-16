package week13.vincent.id.ac.umn;

public class Merchandise extends Item {
    public Merchandise(String id, String name, double price, int stock) {
        super(id, name, price, stock, "Merchandise");
    }

    @Override
    public String getDetail() {
        return "[MERCH] " + name + " | Rp" + price + " | Stok: " + stock;
    }
}