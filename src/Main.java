import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Starting Crypto Exchange Engine ---");

        int numberOfAccounts = 100;
        int numberOfTransactions = 10000;

        List<Account> accounts = new ArrayList<>();
        for (int i = 0; i < numberOfAccounts; i++) {
            accounts.add(new Account("ACC-" + i, 1000.0));
        }

        List<Transaction> transactions = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < numberOfTransactions; i++) {
            Account from = accounts.get(random.nextInt(numberOfAccounts));
            Account to = accounts.get(random.nextInt(numberOfAccounts));

            while (from.getAccountId().equals(to.getAccountId())) {
                to = accounts.get(random.nextInt(numberOfAccounts));
            }

            double amount = 10.0 + (50.0 * random.nextDouble());
            transactions.add(new Transaction(from, to, amount));
        }

        ExchangeEngine engine = new ExchangeEngine(10);

        long startTime = System.currentTimeMillis();

        engine.processTransactions(transactions);
        engine.shutdownAndAwaitTermination();

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        System.out.println("Execution Time: " + duration + " ms");
        System.out.println("Total Transactions: " + numberOfTransactions);
        System.out.println("Successful: " + engine.getSuccessfulCount());
        System.out.println("Failed (Insufficient Funds): " + engine.getFailedCount());

        double totalBalance = accounts.stream().mapToDouble(Account::getBalance).sum();
        System.out.printf("System Total Balance: $%.2f%n", totalBalance);
        System.out.println("--- System Check Completed ---");
    }
}