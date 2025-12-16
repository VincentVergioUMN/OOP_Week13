package week13.vincent.id.ac.umn;

public class Recording extends Item {
    public Recording(String id, String name, double price, int stock) {
        super(id, name, price, stock, "Recording");
    }

    @Override
    public String getDetail() {
        return "[RECORDING] " + name + " | Rp" + price + " | Stok: " + stock;
    }
}