// simple product class, just a name and a price
public class Pizza {
    private final String name;
    private final double price;

    public Pizza(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return String.format(java.util.Locale.US, "%s (%.2f MDL)", name, price);
    }
}
