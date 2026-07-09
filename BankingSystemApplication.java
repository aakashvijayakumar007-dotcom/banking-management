import java.time.LocalDate;
import java.util.Scanner;

/**
 * BankingSystemApplication - Main console application for banking system
 */
public class BankingSystemApplication {
    private Bank bank;
    private Scanner scanner;
    private String currentCustomerId;
    private String currentAccountNumber;

    // Constructor
    public BankingSystemApplication() {
        this.bank = new Bank("SECURE BANK");
        this.scanner = new Scanner(System.in);
        this.currentCustomerId = null;
        this.currentAccountNumber = null;
    }

    // Main method
    public static void main(String[] args) {
        BankingSystemApplication app = new BankingSystemApplication();
        app.run();
    }

    // Run the application
    public void run() {
        displayWelcome();
        boolean running = true;

        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    registerCustomer();
                    break;
                case 2:
                    createAccount();
                    break;
                case 3:
                    deposit();
                    break;
                case 4:
                    withdraw();
                    break;
                case 5:
                    checkBalance();
                    break;
                case 6:
                    transfer();
                    break;
                case 7:
                    viewAccountDetails();
                    break;
                case 8:
                    viewTransactionHistory();
                    break;
                case 9:
                    viewCustomerInfo();
                    break;
                case 10:
                    bank.displayBankInfo();
                    break;
                case 11:
                    exitApplication();
                    running = false;
                    break;
                default:
                    System.out.println("╔════════════════════════════════════╗");
                    System.out.println("║   Invalid choice! Please try again. ║");
                    System.out.println("╚════════════════════════════════════╝\n");
            }
        }
    }

    // Display welcome message
    private void displayWelcome() {
        System.out.println("\n");
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║                                                    ║");
        System.out.println("║         WELCOME TO SECURE BANK                    ║");
        System.out.println("║         Banking System Console v1.0                ║");
        System.out.println("║                                                    ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");
    }

    // Display main menu
    private void displayMainMenu() {
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║               MAIN MENU                            ║");
        System.out.println("╠════════════════════════════════════════════════════╣");
        System.out.println("║ 1.  Register New Customer                          ║");
        System.out.println("║ 2.  Create New Account                             ║");
        System.out.println("║ 3.  Deposit Money                                  ║");
        System.out.println("║ 4.  Withdraw Money                                 ║");
        System.out.println("║ 5.  Check Balance                                  ║");
        System.out.println("║ 6.  Transfer Money                                 ║");
        System.out.println("║ 7.  View Account Details                           ║");
        System.out.println("║ 8.  View Transaction History                       ║");
        System.out.println("║ 9.  View Customer Information                      ║");
        System.out.println("║ 10. View Bank Information                          ║");
        System.out.println("║ 11. Exit                                           ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
    }

    // Register a new customer
    private void registerCustomer() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║         CUSTOMER REGISTRATION                      ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");

        String customerId = "CUST" + (100 + (int)(Math.random() * 900));
        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine().trim();
        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine().trim();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter Phone Number: ");
        String phoneNumber = scanner.nextLine().trim();
        System.out.print("Enter Address: ");
        String address = scanner.nextLine().trim();

        System.out.print("Enter Date of Birth (YYYY-MM-DD): ");
        String dobString = scanner.nextLine().trim();
        LocalDate dob = LocalDate.parse(dobString);

        Customer customer = new Customer(customerId, firstName, lastName, email, phoneNumber, address, dob);
        String result = bank.registerCustomer(customer);

        System.out.println("\n" + result);
        currentCustomerId = customerId;
        pause();
    }

    // Create a new account
    private void createAccount() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║         CREATE NEW ACCOUNT                         ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");

        System.out.print("Enter Customer ID: ");
        String customerId = scanner.nextLine().trim();

        if (!bank.customerExists(customerId)) {
            System.out.println("Customer not found!");
            pause();
            return;
        }

        System.out.print("Enter Initial Balance (₹): ");
        double initialBalance = getDoubleInput();

        System.out.println("\nSelect Account Type:");
        System.out.println("1. SAVINGS");
        System.out.println("2. CHECKING");
        int accountTypeChoice = getIntInput("Enter choice: ");

        String accountType = (accountTypeChoice == 1) ? "SAVINGS" : "CHECKING";
        String result = bank.createAccount(customerId, initialBalance, accountType);

        System.out.println("\n" + result);
        if (result.contains("successfully")) {
            currentAccountNumber = result.substring(result.lastIndexOf(" ") + 1);
        }
        pause();
    }

    // Deposit money
    private void deposit() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║         DEPOSIT MONEY                              ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");

        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine().trim();

        if (!bank.accountExists(accountNumber)) {
            System.out.println("Account not found!");
            pause();
            return;
        }

        System.out.print("Enter Amount to Deposit (₹): ");
        double amount = getDoubleInput();

        String result = bank.deposit(accountNumber, amount);
        System.out.println("\n" + result);
        currentAccountNumber = accountNumber;
        pause();
    }

    // Withdraw money
    private void withdraw() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║         WITHDRAW MONEY                             ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");

        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine().trim();

        if (!bank.accountExists(accountNumber)) {
            System.out.println("Account not found!");
            pause();
            return;
        }

        System.out.print("Enter Amount to Withdraw (₹): ");
        double amount = getDoubleInput();

        String result = bank.withdraw(accountNumber, amount);
        System.out.println("\n" + result);
        currentAccountNumber = accountNumber;
        pause();
    }

    // Check balance
    private void checkBalance() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║         CHECK BALANCE                              ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");

        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine().trim();

        String result = bank.checkBalance(accountNumber);
        System.out.println("\n" + result);
        currentAccountNumber = accountNumber;
        pause();
    }

    // Transfer money
    private void transfer() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║         TRANSFER MONEY                             ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");

        System.out.print("Enter From Account Number: ");
        String fromAccount = scanner.nextLine().trim();

        System.out.print("Enter To Account Number: ");
        String toAccount = scanner.nextLine().trim();

        System.out.print("Enter Amount to Transfer (₹): ");
        double amount = getDoubleInput();

        String result = bank.transfer(fromAccount, toAccount, amount);
        System.out.println("\n" + result);
        pause();
    }

    // View account details
    private void viewAccountDetails() {
        System.out.println("\n");

        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine().trim();

        if (!bank.accountExists(accountNumber)) {
            System.out.println("Account not found!");
            pause();
            return;
        }

        Account account = bank.getAccount(accountNumber);
        account.displayAccountInfo();
        currentAccountNumber = accountNumber;
        pause();
    }

    // View transaction history
    private void viewTransactionHistory() {
        System.out.println("\n");

        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine().trim();

        if (!bank.accountExists(accountNumber)) {
            System.out.println("Account not found!");
            pause();
            return;
        }

        Account account = bank.getAccount(accountNumber);
        account.displayTransactionHistory();
        currentAccountNumber = accountNumber;
        pause();
    }

    // View customer information
    private void viewCustomerInfo() {
        System.out.println("\n");

        System.out.print("Enter Customer ID: ");
        String customerId = scanner.nextLine().trim();

        Customer customer = bank.getCustomer(customerId);
        if (customer == null) {
            System.out.println("Customer not found!");
            pause();
            return;
        }

        customer.displayCustomerInfo();
        currentCustomerId = customerId;
        pause();
    }

    // Exit application
    private void exitApplication() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║                                                    ║");
        System.out.println("║       Thank you for using SECURE BANK              ║");
        System.out.println("║              See you again soon!                   ║");
        System.out.println("║                                                    ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");
        scanner.close();
    }

    // Helper method to get integer input
    private int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            int input = Integer.parseInt(scanner.nextLine().trim());
            return input;
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a valid number.");
            return -1;
        }
    }

    // Helper method to get double input
    private double getDoubleInput() {
        try {
            double input = Double.parseDouble(scanner.nextLine().trim());
            return input;
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a valid number.");
            return -1;
        }
    }

    // Helper method to pause and wait for user input
    private void pause() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
        System.out.println("\n");
    }
}
