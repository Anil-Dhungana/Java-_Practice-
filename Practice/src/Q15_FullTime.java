//Anil Dhungana Student Id- 116292
class Q15_FullTime extends Q15_Employee {
    private double salary;

    public Q15_FullTime(String name, double salary) {
        super(name);
        this.salary = salary;
    }

    public double calculatePay() {
        return salary / 12; // Formulates the monthly payment breakdown
    }
}