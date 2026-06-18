//Anil Dhungana Student Id- 116292
public class Q11_Vehicle {
    protected String name;

    //using constructor to initialize
    public Q11_Vehicle(String name) {
        this.name = name;
    }
    //using getter to read the name
    public String getName() {
        return name;
    }

    // Base calculation method to be overridden by subclasses
    public double calculateFee() {
        return 0.0;
    }
}
