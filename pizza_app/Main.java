import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Pizza margherita = new Pizza("Margherita", 90);
        Pizza pepperoni = new Pizza("Pepperoni", 120);
        Pizza deepDish = new Pizza("Chicago Deep Dish", 150);

        // ---------------- COMMAND ----------------
        System.out.println("=== COMMAND ===");
        Order order = new Order("Marin");
        OrderEditor editor = new OrderEditor();

        editor.execute(new AddPizzaCommand(order, margherita));
        editor.execute(new AddPizzaCommand(order, deepDish));
        editor.execute(new AddPizzaCommand(order, pepperoni));
        System.out.println(order);

        editor.undo();                                            // pepperoni is removed
        editor.execute(new RemovePizzaCommand(order, margherita));
        System.out.println(order);

        editor.undo();                                            // margherita comes back, same position
        System.out.println(order);

        // ---------------- STRATEGY ----------------
        System.out.println("\n=== STRATEGY ===");
        DiscountStrategy[] strategies = {
                new NoDiscount(), new StudentDiscount(), new HolidayDiscount()
        };
        for (DiscountStrategy s : strategies) {
            order.setDiscount(s);   // same order, different algorithm
            System.out.printf(Locale.US, "  %-18s -> total %.2f MDL%n", s.getName(), order.getTotal());
        }
        order.setDiscount(new StudentDiscount());   // the one we keep

        // ---------------- OBSERVER ----------------
        System.out.println("\n=== OBSERVER ===");
        KitchenDisplay kitchen = new KitchenDisplay();
        order.attach(new CustomerNotifier());
        order.attach(kitchen);
        order.attach(new SalesTracker());

        order.setStatus(OrderStatus.PREPARING);
        order.setStatus(OrderStatus.BAKING);
        order.setStatus(OrderStatus.READY);

        System.out.println("  (kitchen screen unsubscribes)");
        order.detach(kitchen);                       // kitchen doesn't need the last step
        order.setStatus(OrderStatus.DELIVERED);

        System.out.println();
        System.out.println(order);
    }
}
