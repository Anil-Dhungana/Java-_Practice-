//Anil dhungana Student id- 116292
public class Q3_AgeMain {
    //methods to validate age
    static void checkEligibility(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be at least 18 to register.");
        }
        System.out.println("Registration successful for age: " + age);
    }

    public static void main(String[] args) {
        try {
            checkEligibility(16);
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
