//Anil dhungana Student Id- 116292
public class Q8_Electronic implements Q8_Discount {
    private String name;
    private double price;

    // using constructor to initialize
    public Q8_Electronic(String name, double price) {
        this.name = name;
        this.price = price;
    }
    //calculate discount price
    public void applyDiscount(double pct) {
        this.price -= this.price * (pct / 100.0);
    }
    // Getters for displaying data
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
}

