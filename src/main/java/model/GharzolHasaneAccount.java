package model;

import enums.AccountType;
import exception.TransactionFailedException;

public class GharzolHasaneAccount extends Account {
    public GharzolHasaneAccount(String accountNumber, double balance, String password,
                                double governmentShare, Member owner) {
        super(accountNumber, balance, password, governmentShare, owner);
    }

    @Override
    public boolean deposit(double amount) {
        throw new TransactionFailedException("Deposits are not allowed for this account.");
    }

    @Override
    public boolean canDeposit(double amount) {
        return false;
    }

    @Override
    public boolean withdraw(double amount) {
        throw new TransactionFailedException("Withdrawals are not allowed for this account.");
    }

    @Override
    protected double getDailyWithdrawalLimit() {
        return 0;
    }

    @Override
    protected double calculateInterest() {
        return 0;
    }

    @Override
    public AccountType getAccountType() {
        return AccountType.GHARZOL_HASANE_ACCOUNT;
    }
}
