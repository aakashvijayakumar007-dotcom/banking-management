import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Account class represents a bank account
 */
public class Account {
    private String accountNumber;
    private double balance;
    private String accountType; // SAVINGS, CHECKING
    private LocalDateTime createdDate;
    private List<Transaction> transactionHistory;
    private boolean isActive;

    // Constructor
    public Account(String accountNumber, double initialBalance, String accountType) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.accountType = accountType;
        this.createdDate = LocalDateTime.now();
        this.transactionHistory = new ArrayList<>();
        this.isActive = true;

        if (initialBalance > 0) {
            transactionHistory.add(new Transaction("INITIAL_DEPOSIT", initialBalance, this.balance));
        }
    }

    // Deposit money
    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        this.balance += amount;
        transactionHistory.add(new Transaction("DEPOSIT", amount, this.balance));
        return true;
    }

    // Withdraw money
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > this.balance) {
            return false;
        }
        this.balance -= amount;
        transactionHistory.add(new Transaction("WITHDRAWAL", amount, this.balance));
        return true;
    }

    // Transfer money to another account
    public boolean transfer(Account recipient, double amount) {
        if (amount <= 0 || amount > this.balance || recipient == null) {
            return false;
        }
        this.balance -= amount;
        recipient.balance += amount;
        this.transactionHistory.add(new Transaction("TRANSFER_OUT", amount, this.balance));
        recipient.transactionHistory.add(new Transaction("TRANSFER_IN", amount, recipient.balance));
        return true;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(transactionHistory);
    }

    public boolean isActive() {
        return isActive;
    }

    // Display account details
    public void displayAccountInfo() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║      ACCOUNT INFORMATION           ║");
        System.out.println("╠════════════════════════════════════╣");
        System.out.printf("║ Account Number: %-20s ║%n", accountNumber);
        System.out.printf("║ Account Type:   %-20s ║%n", accountType);
        System.out.printf("║ Balance:        ₹ %-17.2f ║%n", balance);
        System.out.printf("║ Status:         %-20s ║%n", (isActive ? "ACTIVE" : "INACTIVE"));
        System.out.printf("║ Created On:     %-20s ║%n", createdDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println("╚════════════════════════════════════╝");
    }

    // Display transaction history
    public void displayTransactionHistory() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║              TRANSACTION HISTORY                              ║");
        System.out.println("╠═══════════════════════════════════════════════════════════════╣");
        System.out.println("║ Date & Time              │ Type        │ Amount    │ Balance  ║");
        System.out.println("╠═══════════════════════════════════════════════════════════════╣");

        if (transactionHistory.isEmpty()) {
            System.out.println("║ No transactions available                                     ║");
        } else {
            for (Transaction txn : transactionHistory) {
                System.out.println(txn.getFormattedTransaction());
            }
        }
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");
    }
}
