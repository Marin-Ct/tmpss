// STRATEGY: every discount is a separate class with the same interface

public interface DiscountStrategy {
    double apply(double total);   // takes the price, returns the new price
    String getName();
}

// no discount, price stays the same
class NoDiscount implements DiscountStrategy {
    public double apply(double total) { return total; }
    public String getName() { return "No discount"; }
}

// students pay 10% less
class StudentDiscount implements DiscountStrategy {
    public double apply(double total) { return total * 0.90; }
    public String getName() { return "Student (-10%)"; }
}

// holiday: fixed 30 MDL off, but never below 0
class HolidayDiscount implements DiscountStrategy {
    public double apply(double total) { return Math.max(0, total - 30); }
    public String getName() { return "Holiday (-30 MDL)"; }
}
