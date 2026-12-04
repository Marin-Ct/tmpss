// OBSERVER: everyone who wants to know about order changes implements this

public interface OrderObserver {
    void update(Order order);   // called by the order when its status changes
}

// sends a message to the customer
class CustomerNotifier implements OrderObserver {
    public void update(Order order) {
        System.out.println("  [SMS to " + order.getCustomer() + "] Order #"
                + order.getId() + " is now " + order.getStatus());
    }
}

// the screen in the kitchen
class KitchenDisplay implements OrderObserver {
    public void update(Order order) {
        System.out.println("  [Kitchen screen] Order #" + order.getId()
                + " -> " + order.getStatus());
    }
}

// counts the money, only cares about delivered orders
class SalesTracker implements OrderObserver {
    private double sales = 0;

    public void update(Order order) {
        if (order.getStatus() == OrderStatus.DELIVERED) {
            sales += order.getTotal();
            System.out.println("  [Manager] Sales today: " + String.format(java.util.Locale.US, "%.2f", sales) + " MDL");
        }
    }
}
