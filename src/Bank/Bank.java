package Bank;

import java.util.*;

 public class Bank {
    private final int routingNumber;
    private long lastTransactionId;
    private final Map<String, BankCustomer> customers;

    public Bank(int routingNumber) {
        this.routingNumber = routingNumber;
        this.lastTransactionId = 0;
        this.customers = new HashMap<>();
    }

    public int getRoutingNumber() {
        return routingNumber;
    }

    public long getLastTransactionId() {
        return lastTransactionId;
    }

    public Map<String, BankCustomer> getCustomers() {
        return Collections.unmodifiableMap(customers);
    }

    public BankCustomer getCustomer(String customerId) {
        return customers.get(customerId);
    }

    public void addCustomer(String name, double checkingInitialDeposit, double savingsInitialDeposit) {
        int customerIdInt = customers.size() + 1;
        BankCustomer customer = BankCustomer.createCustomer(name, customerIdInt);
        customer.setInitialDeposits(checkingInitialDeposit, savingsInitialDeposit);
        customers.put(customer.getCustomerId(), customer);
    }

    public void doTransaction(String customerId, BankAccount.AccountType type, double amount) {
        BankCustomer customer = customers.get(customerId);
        if (customer == null) {
            throw new IllegalArgumentException("Customer not found: " + customerId);
        }

        BankAccount account = customer.getAccount(type);
        if (account == null) {
            throw new IllegalArgumentException("Account type not found: " + type);
        }

        lastTransactionId++;
        account.commitTransaction(routingNumber, lastTransactionId, customerId, amount);
    }
}
