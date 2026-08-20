import java.util.UUID;

public class Transaction {
    private final String transactionId;
    private final Account fromAccount;
    private final Account toAccount;
    private final double amount;

    public Transaction(Account fromAccount, Account toAccount, double amount) {
        this.transactionId = UUID.randomUUID().toString();
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public Account getFromAccount() {
        return fromAccount;
    }

    public Account getToAccount() {
        return toAccount;
    }

    public double getAmount() {
        return amount;
    }
}