package ru.kovaleva.itk;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentBank {

    private final Map<Long, BankAccount> accounts = new ConcurrentHashMap<>();

    public BankAccount createAccount(long initialBalance) {
        BankAccount account = new BankAccount(initialBalance);
        accounts.put(account.getId(), account);
        return account;
    }

    public void transfer(BankAccount from, BankAccount to, long amount) {
        if (from == to) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        BankAccount first = from.getId() < to.getId() ? from : to;
        BankAccount second = first == from ? to : from;

        first.lock();
        second.lock();
        try {
            if (from.withdraw(amount)) {
                to.deposit(amount);
            } else {
                System.out.println("Not enough funds on account " + from.getId());
            }
        } finally {
            second.unlock();
            first.unlock();
        }
    }

    public long getTotalBalance() {
        return accounts.values().stream()
                .mapToLong(acc -> acc.getBalance().longValue())
                .sum();
    }
}
