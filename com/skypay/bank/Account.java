package com.skypay.bank;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Account {

    private int balance = 0;
    private final List<Transaction> transactions = new ArrayList<>();

    public void deposit(int amount, String date) {
        validateAmount(amount);
        balance += amount;
        transactions.add(new Transaction(date, amount, balance));
    }

    public void withdraw(int amount, String date) {
        validateAmount(amount);

        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds");
        }

        balance -= amount;
        transactions.add(new Transaction(date, -amount, balance));
    }

    public void printStatement() {
        System.out.println("DATE       | AMOUNT | BALANCE");

        List<Transaction> reversed = new ArrayList<>(transactions);
        Collections.reverse(reversed);

        for (Transaction t : reversed) {
            System.out.println(t.date + " | " + t.amount + " | " + t.balanceAfter);
        }
    }

    private void validateAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    private static class Transaction {
        final String date;
        final int amount;
        final int balanceAfter;

        Transaction(String date, int amount, int balanceAfter) {
            this.date = date;
            this.amount = amount;
            this.balanceAfter = balanceAfter;
        }
    }
}
