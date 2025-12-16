package week13.vincent.id.ac.umn;

public abstract class Item {
    protected String id;
    protected String name;
    protected double price;
    protected int stock;
    protected String category;

    public Item(String id, String name, double price, int stock, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public abstract String getDetail(); // abstract method

    public final double getPrice() { // final method
        return price;
    }

    public void reduceStock(int qty) throws Exception {
        if (qty > stock) {
            throw new Exception("Stok tidak mencukupi!");
        }
        stock -= qty;
    }

    public String toFileString() {
        return id + "," + name + "," + price + "," + stock + "," + category;
    }

    // getter & setter
    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getStock() { return stock; }
}