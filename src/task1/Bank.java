package task1;

public class Bank {

    public void transfer(Account source, Account target, int value) {
        Account firstLock = source.getId() < target.getId() ? source : target;
        Account secondLock = source.getId() < target.getId() ? target : source;

        firstLock.getLock().lock();
        try {
            secondLock.getLock().lock();
            try {
                if (source.getBalance() >= value) {
                    source.withdraw(value);
                    target.deposit(value);
                }
            } finally {
                secondLock.getLock().unlock();
            }
        } finally {
            firstLock.getLock().unlock();
        }
    }
}
