//Anil Dhungana Student Id- 116292
//Abstract Class
abstract class Q15_Employee {
    protected String name;

    public Q15_Employee(String name) {
        this.name = name;
    }
// Polymorphic method signature
    public abstract double calculatePay();
    public String getName() {
        return name;
    }
}
