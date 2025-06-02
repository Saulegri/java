package Bank;

import java.util.*;

 public class BankCustomer {
    private final String name;
    private final int customerId;
    private final List<BankAccount> accounts;

    private BankCustomer(String name, int customerId) {
        this.name = name;
        this.customerId = customerId;
        this.accounts = new ArrayList<>();

        accounts.add(new BankAccount(BankAccount.AccountType.CHECKING, 0.0));
        accounts.add(new BankAccount(BankAccount.AccountType.SAVINGS, 0.0));
    }

    static BankCustomer createCustomer(String name, int customerId) {
        return new BankCustomer(name, customerId);
    }

    public String getCustomerId() {
        return String.format("%015d", customerId);
    }

    public String getName() {
        return name;
    }

    public List<BankAccount> getAccounts() {
        return Collections.unmodifiableList(new ArrayList<>(accounts));
    }

    public BankAccount getAccount(BankAccount.AccountType type) {
        return accounts.stream()
                .filter(account -> account.getAccountType() == type)
                .findFirst()
                .orElse(null);
    }

    void setInitialDeposits(double checkingDeposit, double savingsDeposit) {
        getAccount(BankAccount.AccountType.CHECKING).commitTransaction(0, 0, getCustomerId(), checkingDeposit);
        getAccount(BankAccount.AccountType.SAVINGS).commitTransaction(0, 0, getCustomerId(), savingsDeposit);
    }
}