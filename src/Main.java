import Bank.Bank;
import Bank.BankCustomer;
import Bank.BankAccount;
import Transaction.Transaction;


import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        Bank bank = new Bank(123456789);
        bank.addCustomer("Saule Gri", 1000.0, 500.0);

        String customerId = "000000000000001";
        BankCustomer customer = bank.getCustomer(customerId);

        if (customer != null) {
            System.out.println("Customer: " + customer.getName());
            System.out.println("Customer ID: " + customer.getCustomerId());

            BankAccount checkingAccount = customer.getAccount(BankAccount.AccountType.CHECKING);
            BankAccount savingsAccount = customer.getAccount(BankAccount.AccountType.SAVINGS);

            System.out.println("Checking Balance: €" + checkingAccount.getBalance());
            System.out.println("Savings Balance: €" + savingsAccount.getBalance());

            try {
                bank.doTransaction(customerId, BankAccount.AccountType.CHECKING, -100.0);
                bank.doTransaction(customerId, BankAccount.AccountType.SAVINGS, 200.0);
                bank.doTransaction(customerId, BankAccount.AccountType.CHECKING, 50.0);

                System.out.println("\nAfter transactions:");
                System.out.println("Checking Balance: €" + checkingAccount.getBalance());
                System.out.println("Savings Balance: €" + savingsAccount.getBalance());

                System.out.println("\nChecking Account Transactions:");
                Map<Long, Transaction> transactions = checkingAccount.getTransactions();
                for (Transaction transaction : transactions.values()) {
                    System.out.println(transaction);
                }

                try {
                    transactions.clear();
                } catch (UnsupportedOperationException e) {
                    System.out.println("\nTransactions map is unmodifiable");
                }

                List<BankAccount> accounts = customer.getAccounts();
                System.out.println("\nNumber of accounts: " + accounts.size());

                try {
                    accounts.clear();
                } catch (UnsupportedOperationException e) {
                    System.out.println("Accounts list is unmodifiable");
                }

            } catch (IllegalArgumentException e) {
                System.err.println("Transaction failed: " + e.getMessage());
            }
        }
    }
}