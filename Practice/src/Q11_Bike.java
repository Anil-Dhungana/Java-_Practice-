//Anil Dhungana Student Id- 116292
public class Q11_Bike extends Q11_Vehicle {
    //constructor for this child class
    public Q11_Bike(String name) {
        super(name);
    }
    public double calculateFee() {
        // Flat rate of $15.00 for renting a bike
        return 15.00;
    }
}

