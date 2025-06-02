package Bank;


import Transaction.Transaction;

import java.util.*;

public class BankAccount {

    public enum AccountType {CHECKING, SAVINGS}
    private final AccountType accountType;
    private double balance;
    private final Map<Long, Transaction> transactions;

    public BankAccount(AccountType accountType, double initialBalance) {
        this.accountType = accountType;
        this.balance = initialBalance;
        this.transactions = new HashMap<>();
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public Map<Long, Transaction> getTransactions() {
        return Collections.unmodifiableMap(transactions);
    }

    public void commitTransaction(int routingNumber, long transactionId, String customerId, double amount) {
        if (balance + amount < 0) {
            throw new IllegalArgumentException("Insufficient funds.");
        }

        balance += amount;

        Transaction transaction = new Transaction(routingNumber, Integer.parseInt(customerId), transactionId, amount);
        transactions.put(transactionId, transaction);
    }
}