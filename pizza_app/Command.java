// COMMAND: every action on the order is an object that knows how to undo itself

public interface Command {
    void execute();
    void undo();
    String describe();
}

// adds a pizza to the order
class AddPizzaCommand implements Command {
    private final Order order;
    private final Pizza pizza;

    AddPizzaCommand(Order order, Pizza pizza) {
        this.order = order;
        this.pizza = pizza;
    }

    public void execute() { order.addPizza(pizza); }
    public void undo() { order.removePizza(pizza); }   // opposite of execute
    public String describe() { return "add " + pizza.getName(); }
}

// removes a pizza from the order
class RemovePizzaCommand implements Command {
    private final Order order;
    private final Pizza pizza;
    private int index = -1;   // remembered, so undo puts it back in the same place

    RemovePizzaCommand(Order order, Pizza pizza) {
        this.order = order;
        this.pizza = pizza;
    }

    public void execute() { index = order.removePizza(pizza); }
    public void undo() { if (index >= 0) order.addPizzaAt(index, pizza); }
    public String describe() { return "remove " + pizza.getName(); }
}
