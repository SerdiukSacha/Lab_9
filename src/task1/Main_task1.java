package task1;

import java.util.*;
import java.util.concurrent.*;

public class Main_task1 {
    public static void main(String[] args) throws InterruptedException {

        Bank bankSystem = new Bank();
        Random random = new Random();
        int accountTotal = 500;
        int operationCount = 5000;
        List<Account> accountList = new ArrayList<>();

        for (int i = 0; i < accountTotal; i++) {
            accountList.add(new Account(i, random.nextInt(3000)));
        }

        int initialBalanceSum = accountList.stream().mapToInt(Account::getBalance).sum();

        ExecutorService executor = Executors.newFixedThreadPool(200);

        for (int i = 0; i < operationCount; i++) {
            executor.execute(() -> {
                Account source = accountList.get(random.nextInt(accountTotal));
                Account target = accountList.get(random.nextInt(accountTotal));
                if (source == target) return;

                int transferValue = random.nextInt(100);
                bankSystem.transfer(source, target, transferValue);
            });
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        int resultBalanceSum = accountList.stream().mapToInt(Account::getBalance).sum();

        System.out.println("Initial sum: " + initialBalanceSum);
        System.out.println("Final sum: " + resultBalanceSum);
        System.out.println(initialBalanceSum == resultBalanceSum ? "All OK!" : "ERROR!");
    }
}
