package model;

import enums.AccountType;

public class GharzolHasaneAccount extends Account {
    public GharzolHasaneAccount(String accountNumber, double balance, String password,
                                double governmentShare, Member owner) {
        super(accountNumber, balance, password, governmentShare, owner);
    }

    @Override
    public boolean deposit(double amount) {
        return false;
    }

    @Override
    public boolean canDeposit(double amount) {
        return false;
    }

    @Override
    public boolean withdraw(double amount) {
        return false;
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
