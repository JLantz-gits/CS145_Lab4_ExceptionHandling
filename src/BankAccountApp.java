import java.util.Scanner;
import java.util.InputMismatchException;
// Class to handle user input and control flow of bank account operations.
public class BankAccountApp {
    // New scanner to intake user input.
    private final Scanner scanner;
    // BankAccount object that stores and manages balance.
    private final BankAccount bankAccount;

    /* Boolean to control main loop, allows for user to continue to play around
    with all settings and functions until the exit function is called.
     */
    private boolean running;

    // Constructor method to initialize objects and functionality.
    public BankAccountApp() {
        scanner = new Scanner(System.in);
        // Create starting balance of $1,000 in account.
        bankAccount = new BankAccount(1000.00);
        running = true;
    }

    // Method specifically for starting main loop, responsible for catching exceptions.
    public void start() {
        // Main loop attached to boolean
        while (running) {
            // Displays menu to user
            displayMenu();
            // Try block to surround all menu selections and may throw exceptions.
            try {
                int choice = scanner.nextInt();
                handleChoice(choice);
            }
            catch (InsufficientFundsException e) {
                // Displays message stored in specific exception.
                System.out.println(e.getMessage());
            }
            // Catches any invalid inputs, like a letter instead of a number.
            catch (Exception e) {
                // Displays message associated with a general exception.
                System.out.println("Invalid choice. Enter a number.");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    // Method to display menu options to the user.
    private void displayMenu() {
        System.out.println("\nAccount Menu: Please choose one of these options:");
        System.out.println("\n1. Make a Deposit");
        System.out.println("2. Make a Withdraw");
        System.out.println("3. Display Balance");
        System.out.println("4. Exit");
    }

    /* Method to initialize which function within menu will be called from
    BankAccountApp class.
     */
    private void handleChoice(int choice) throws InsufficientFundsException {
            switch (choice) {
                // Calls deposit method.
                case 1:
                    deposit();
                    break;
                // Calls withdraw method.
                case 2:
                    withdraw();
                    break;
                case 3:
                // Calls showBalance method.
                    showBalance();
                    break;
                // Calls exit method, terminates program.
                case 4:
                    exit();
                    break;
                // Handles improper menu inputs.
                default:
                    System.out.println("Invalid choice. Choose from 1 to 4");
            }
    }
    // Method to handle deposit logic in BankAccount.
    private void deposit() {
        System.out.println("Enter deposit amount: ");
        try {
            double amount = scanner.nextDouble();
            // Add amount to existing account total.
            bankAccount.deposit(amount);
            System.out.println("Deposited " + amount + " into account, new balance: "
            + bankAccount.getBalance());
        } catch (InputMismatchException e) {
            System.out.println("Invalid deposit amount");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Method to handle withdraw logic, throws exception in case of invalid logic.
    private void withdraw() throws InsufficientFundsException {
        System.out.println("Enter withdrawal amount: ");
        try {
            double amount = scanner.nextDouble();
            // Subtract amount from existing amount total.
            bankAccount.withdraw(amount);
            System.out.println("Withdraw Successful, new balance: " +
            bankAccount.getBalance());
        } catch (InputMismatchException e) {
            System.out.println("Invalid withdrawal amount");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Method to display current balance.
    private void showBalance() {
        System.out.printf("Current balance is $%.2f%n", bankAccount.getBalance());
    }

    // Method to terminate and exit bank account program.
    private void exit() {
        running = false;
        System.out.println("Goodbye!");
    }
}
