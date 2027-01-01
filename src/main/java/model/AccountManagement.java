package model;

import exception.TransactionFailedException;

public class AccountManagement {
    public boolean deposit(Account account, double amount) {
        return account != null && account.deposit(amount);
    }

    public boolean withdraw(Account account, double amount) {
        return account != null && account.withdraw(amount);
    }

    public boolean applyInterest(Account account) {
        return account != null && account.applyInterest();
    }

    public boolean transfer(Account sourceAccount, Account targetAccount, double amount) {
        if (sourceAccount == null || targetAccount == null || sourceAccount == targetAccount) {
            throw new TransactionFailedException("Choose two different accounts.");
        }
        if (!targetAccount.canDeposit(amount)) {
            throw new TransactionFailedException("Destination cannot receive this amount.");
        }
        if (!sourceAccount.withdraw(amount)) {
            return false;
        }
        if (!targetAccount.deposit(amount)) {
            sourceAccount.setBalance(sourceAccount.getBalance() + amount);
            return false;
        }
        return true;
    }
}
