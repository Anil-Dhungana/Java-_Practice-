//Anil Dhungana Student ID- 116292
public class Q10_AtmFinal {
    public static void main(String[] args) {
        // Instantiate account with an initial balance of $500.00
        Q10_AtmSimulation account = new Q10_AtmSimulation(500.00);

        System.out.println("--- Starting ATM Session ---");
        System.out.println("Initial Balance: $" + account.getBalance());
        System.out.println();

        //  Valid withdrawal
        System.out.println("Attempting to withdraw $150.00...");
        account.withdraw(150.00);
        System.out.println("Current Balance: $" + account.getBalance());
        System.out.println();

        System.out.println("Attempting to withdraw $400.00...");
        account.withdraw(400.00);
        System.out.println("Current Balance: $" + account.getBalance());
        System.out.println();

        //shows that negative amount cannot be withdrawn
        System.out.println("Attempting to withdraw -$50.00...");
        account.withdraw(-50.00);
        System.out.println("Current Balance: $" + account.getBalance());
        System.out.println();

        System.out.println("--- ATM Session Closed ---");
    }
}
