import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Transaction class represents a single transaction
 */
public class Transaction {
    private String transactionType;
    private double amount;
    private double balanceAfter;
    private LocalDateTime timestamp;
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    // Constructor
    public Transaction(String transactionType, double amount, double balanceAfter) {
        this.transactionType = transactionType;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.timestamp = LocalDateTime.now();
    }

    // Getters
    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    // Get formatted transaction for display
    public String getFormattedTransaction() {
        String type = String.format("%-11s", formatTransactionType(transactionType));
        String amountStr = String.format("%-9.2f", amount);
        String balanceStr = String.format("%-8.2f", balanceAfter);
        String dateStr = timestamp.format(dateFormatter);
        
        return String.format("║ %-23s │ %-11s │ %-9s │ %-8s ║%n", dateStr, type, amountStr, balanceStr);
    }

    // Format transaction type for display
    private String formatTransactionType(String type) {
        return switch (type) {
            case "DEPOSIT" -> "DEPOSIT";
            case "WITHDRAWAL" -> "WITHDRAW";
            case "TRANSFER_OUT" -> "TRF-OUT";
            case "TRANSFER_IN" -> "TRF-IN";
            case "INITIAL_DEPOSIT" -> "INITIAL";
            default -> type;
        };
    }

    @Override
    public String toString() {
        return String.format("[%s] %s: ₹%.2f (Balance: ₹%.2f)", 
            timestamp.format(dateFormatter), transactionType, amount, balanceAfter);
    }
}
