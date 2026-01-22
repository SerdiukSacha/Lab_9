package task1;

import java.util.concurrent.locks.ReentrantLock;

public class Account {

    private final int accountId;
    private int currentBalance;
    private final ReentrantLock mutex = new ReentrantLock();

    public Account(int accountId, int startBalance) {
        this.accountId = accountId;
        this.currentBalance = startBalance;
    }

    public int getId() {
        return accountId;
    }

    public int getBalance() {
        return currentBalance;
    }

    public ReentrantLock getLock() {
        return mutex;
    }

    public void deposit(int value) {
        currentBalance += value;
    }

    public void withdraw(int value) {
        if (currentBalance < value) {
            throw new IllegalArgumentException("Not enough funds in the account!");
        }
        currentBalance -= value;
    }
}
