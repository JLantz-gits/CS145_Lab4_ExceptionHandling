/*
Class to represent and quantify a working bank account with
working operations and exceptions.
 */
public class BankAccount {
    // Variable to store current balance of bank account.
    private double balance;

    // Constructor method to establish and store current bank account.
    public BankAccount(double balance) {
        this.balance = balance;
    }

    // Method to add money to bank account, throws exception for negative deposits.
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be greater than $0.");
        }
        balance += amount;
    }

    /* Method to withdraw money from bank account, throws exception for withdraws that
    would result in bank account balance being below $0.
     */
    public void withdraw(double amount) throws InsufficientFundsException {
        // Check if withdraw amount is a positive integer and logic makes sense.
        if (amount <= 0) {
            /* Throw custom checked exception if needed, stops normal execution
            and requires code to handle incorrect logic from input.
             */
            throw new IllegalArgumentException("You can't withdraw negative $.");
        }

        // Check if withdraw amount is greater than account balance.
        if (amount > balance) {
            /* Throw custom checked exception if needed, stops normal execution
            and requires code to handle incorrect logic from input.
             */
            throw new InsufficientFundsException("Insufficient funds.");
        }
        /* If no exception is required, continue normal code execution
        and subtract amount from existing bank account balance.
         */
        balance -= amount;
    }

    // Method to store and display current bank account balance, doesn't require exception.
    public double getBalance() {
        return balance;
    }

}
