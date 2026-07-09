import java.util.HashMap;
import java.util.Map;

/**
 * Bank class manages all banking operations
 */
public class Bank {
    private String bankName;
    private Map<String, Customer> customers;
    private Map<String, Account> accounts;
    private int accountNumberCounter;
    private int customerIdCounter;

    // Constructor
    public Bank(String bankName) {
        this.bankName = bankName;
        this.customers = new HashMap<>();
        this.accounts = new HashMap<>();
        this.accountNumberCounter = 1000;
        this.customerIdCounter = 100;
    }

    // Register a new customer
    public String registerCustomer(Customer customer) {
        if (customers.containsKey(customer.getCustomerId())) {
            return "Customer already exists!";
        }
        customers.put(customer.getCustomerId(), customer);
        return "Customer registered successfully! ID: " + customer.getCustomerId();
    }

    // Create a new account for a customer
    public String createAccount(String customerId, double initialBalance, String accountType) {
        if (!customers.containsKey(customerId)) {
            return "Customer not found!";
        }

        accountNumberCounter++;
        String accountNumber = "ACC" + accountNumberCounter;
        Account account = new Account(accountNumber, initialBalance, accountType);
        accounts.put(accountNumber, account);
        
        return "Account created successfully! Account Number: " + accountNumber;
    }

    // Deposit money into an account
    public String deposit(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            return "Account not found!";
        }

        if (account.deposit(amount)) {
            return String.format("Deposit successful! Amount: ₹%.2f | New Balance: ₹%.2f", amount, account.getBalance());
        }
        return "Deposit failed! Invalid amount.";
    }

    // Withdraw money from an account
    public String withdraw(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            return "Account not found!";
        }

        if (account.withdraw(amount)) {
            return String.format("Withdrawal successful! Amount: ₹%.2f | New Balance: ₹%.2f", amount, account.getBalance());
        }
        return "Withdrawal failed! Insufficient balance or invalid amount.";
    }

    // Check balance
    public String checkBalance(String accountNumber) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            return "Account not found!";
        }
        return String.format("Account Balance: ₹%.2f", account.getBalance());
    }

    // Transfer money between accounts
    public String transfer(String fromAccountNumber, String toAccountNumber, double amount) {
        Account fromAccount = accounts.get(fromAccountNumber);
        Account toAccount = accounts.get(toAccountNumber);

        if (fromAccount == null || toAccount == null) {
            return "One or both accounts not found!";
        }

        if (fromAccount.transfer(toAccount, amount)) {
            return String.format("Transfer successful! Amount: ₹%.2f transferred from %s to %s", 
                amount, fromAccountNumber, toAccountNumber);
        }
        return "Transfer failed! Insufficient balance or invalid amount.";
    }

    // Get customer information
    public Customer getCustomer(String customerId) {
        return customers.get(customerId);
    }

    // Get account information
    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    // Check if account exists
    public boolean accountExists(String accountNumber) {
        return accounts.containsKey(accountNumber);
    }

    // Check if customer exists
    public boolean customerExists(String customerId) {
        return customers.containsKey(customerId);
    }

    // Get bank name
    public String getBankName() {
        return bankName;
    }

    // Display bank information
    public void displayBankInfo() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║                  BANK INFORMATION                  ║");
        System.out.println("╠════════════════════════════════════════════════════╣");
        System.out.printf("║ Bank Name:     %-37s ║%n", bankName);
        System.out.printf("║ Total Customers: %-34d ║%n", customers.size());
        System.out.printf("║ Total Accounts:  %-34d ║%n", accounts.size());
        System.out.println("╚════════════════════════════════════════════════════╝\n");
    }

    // Get total deposits in bank
    public double getTotalDeposits() {
        return accounts.values().stream()
                .mapToDouble(Account::getBalance)
                .sum();
    }
}
