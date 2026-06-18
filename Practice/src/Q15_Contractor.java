//Anil Dhungana Student Id- 116292
class Q15_Contractor extends Q15_Employee {
    private double hourlyRate;
    private double hours;

    public Q15_Contractor(String name, double rate, double hours) {
        super(name);
        this.hourlyRate = rate;
        this.hours = hours;
    }
    public double calculatePay() {
        return hourlyRate * hours; // Calculates payment by total logged workload hours
    }
}
