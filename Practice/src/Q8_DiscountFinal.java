//Anil dhungana Student Id- 116292
public class Q8_DiscountFinal {
    public static void main(String[] args) {
        // Create an array of Electronics items
        Q8_Electronic[] inventory = {
                new Q8_Electronic("Laptop", 1000.00),
                new Q8_Electronic("Smartphone", 800.00),
                new Q8_Electronic("Wireless Headphones", 200.00)
        };
     //printing the header
        System.out.println("----- Price Before Discount ----");
        for (Q8_Electronic e : inventory) {
            System.out.println(e.getName() + ": $" + e.getPrice());
        }

        // Apply a 10% discount to every item in the inventory
        for (Q8_Electronic e : inventory) {
            e.applyDiscount(10.0);
        }

        System.out.println("\n----- Price After 10% Discount -----");
        for (Q8_Electronic e : inventory) {
            //print the new price after discount
            System.out.println(e.getName() + ": $" + e.getPrice());
        }
    }
}

