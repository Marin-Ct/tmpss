import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// the order is the Subject for Observer and the Context for Strategy
public class Order {
    private static int counter = 0;

    private final int id;
    private final String customer;
    private final List<Pizza> pizzas = new ArrayList<>();
    private DiscountStrategy discount = new NoDiscount();      // Strategy, can be changed any time
    private OrderStatus status = OrderStatus.NEW;
    private final List<OrderObserver> observers = new ArrayList<>();  // Observer list

    public Order(String customer) {
        this.id = ++counter;
        this.customer = customer;
    }

    // ---- Observer: subscribe / unsubscribe / notify ----
    public void attach(OrderObserver o) { observers.add(o); }
    public void detach(OrderObserver o) { observers.remove(o); }

    private void notifyObservers() {
        for (OrderObserver o : observers) {
            o.update(this);
        }
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
        notifyObservers();   // every change is sent to all observers
    }

    // ---- Strategy: the order doesn't know how the discount is calculated ----
    public void setDiscount(DiscountStrategy discount) { this.discount = discount; }
    public DiscountStrategy getDiscount() { return discount; }

    public double getSubtotal() {
        double sum = 0;
        for (Pizza p : pizzas) sum += p.getPrice();
        return sum;
    }

    public double getTotal() { return discount.apply(getSubtotal()); }

    // ---- pizza list (used by the Commands) ----
    public void addPizza(Pizza p) { pizzas.add(p); }
    public void addPizzaAt(int index, Pizza p) { pizzas.add(index, p); }

    public int removePizza(Pizza p) {      // returns the old position, needed for undo
        int index = pizzas.indexOf(p);
        if (index >= 0) pizzas.remove(index);
        return index;
    }

    public int getId() { return id; }
    public String getCustomer() { return customer; }
    public OrderStatus getStatus() { return status; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order #").append(id).append(" for ").append(customer)
          .append(" [").append(status).append("]\n");
        for (Pizza p : pizzas) sb.append("   - ").append(p).append("\n");
        sb.append(String.format(Locale.US, "   Subtotal: %.2f MDL | %s | TOTAL: %.2f MDL",
                getSubtotal(), discount.getName(), getTotal()));
        return sb.toString();
    }
}
