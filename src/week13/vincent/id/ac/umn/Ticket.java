package week13.vincent.id.ac.umn;

public class Ticket extends Item {
    public Ticket(String id, String name, double price, int stock) {
        super(id, name, price, stock, "Ticket");
    }

    @Override
    public String getDetail() {
        return "[TICKET] " + name + " | Rp" + price + " | Stok: " + stock;
    }
}