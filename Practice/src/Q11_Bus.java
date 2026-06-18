//Anil Dhungana Student Id- 116292
public class Q11_Bus extends Q11_Vehicle {
    private int capacity;

    //constructor to initialize
    public Q11_Bus(String name, int capacity) {
        super(name);
        this.capacity = capacity;
    }

    public double calculateFee() {
        return 100.00 + (this.capacity * 5.00);
    }
}

