package ru.kovaleva.itk;

import java.math.BigDecimal;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {

    private final long id;

    private BigDecimal balance;

    private final ReentrantLock lock = new ReentrantLock();

    private static long idCounter = 1;

    public BankAccount(long initialBalance) {
        this.id = idCounter++;
        this.balance = BigDecimal.valueOf(initialBalance);
    }

    public long getId() {
        return id;
    }

    public BigDecimal getBalance() {
        lock.lock();
        try {
            return balance;
        } finally {
            lock.unlock();
        }
    }

    public void deposit(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive");
        }
        lock.lock();
        try {
            balance = balance.add(BigDecimal.valueOf(amount));
        } finally {
            lock.unlock();
        }
    }

    public boolean withdraw(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw must be positive");
        }
        lock.lock();
        try {
            if (balance.compareTo(BigDecimal.valueOf(amount)) >= 0) {
                balance = balance.subtract(BigDecimal.valueOf(amount));
                return true;
            }
            return false;
        } finally {
            lock.unlock();
        }
    }

    public void lock() {
        lock.lock();
    }

    public void unlock() {
        lock.unlock();
    }
}
