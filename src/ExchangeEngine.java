import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class ExchangeEngine {

    private final ExecutorService executor;
    private final AtomicInteger successfulTransactions;
    private final AtomicInteger failedTransactions;

    public ExchangeEngine(int threadCount) {
        this.executor = Executors.newFixedThreadPool(threadCount);
        this.successfulTransactions = new AtomicInteger(0);
        this.failedTransactions = new AtomicInteger(0);
    }

    public void processTransactions(List<Transaction> transactions) {
        for (Transaction tx : transactions) {
            executor.submit(() -> executeTransaction(tx));
        }
    }

    private void executeTransaction(Transaction tx) {
        Account from = tx.getFromAccount();
        Account to = tx.getToAccount();
        double amount = tx.getAmount();

        if (from.withdraw(amount)) {
            to.deposit(amount);
            successfulTransactions.incrementAndGet();
        } else {
            failedTransactions.incrementAndGet();
        }
    }

    public void shutdownAndAwaitTermination() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    public int getSuccessfulCount() {
        return successfulTransactions.get();
    }

    public int getFailedCount() {
        return failedTransactions.get();
    }
}