//Anil Dhungana Student ID- 116292
public class Q10_AtmSimulation {
        private double balance;

        // Constructor to initialize
        public Q10_AtmSimulation(double initialBalance) {
            if (initialBalance >= 0) {
                this.balance = initialBalance;
            } else {
                this.balance = 0;
            }
        }
       //using  getter
        public double getBalance() {
            return this.balance;
        }
        //using logic
        public void withdraw(double amt) {
            if (amt > 0 && amt <= balance) {
                balance -= amt;
                System.out.println("Success: Withdrew $" + amt);
            } else if (amt <= 0) {
                System.out.println("Transaction Failed: Withdrawal amount must be greater than zero.");
            } else {
                System.out.println("Transaction Failed: Insufficient funds. (Attempted to withdraw: $" + amt + ")");
            }
        }
        //handling the deposited updates
        public void deposit(double amt) {
            if (amt > 0) {
                balance += amt;
                System.out.println("Success: Deposited $" + amt);
            } else {
                System.out.println("Transaction Failed: Deposit amount must be positive.");
            }
        }
    }


