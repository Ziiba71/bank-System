package model;

import enums.AccountType;
import exception.InvalidAccountException;

public class LongTermAccount extends Account {
    private final double monthlyInterestRate;
    private final double withdrawalLimit = 100.0;

    public LongTermAccount(String accountNumber, double balance, String password,
                           double governmentShare, Member owner, double monthlyInterestRate) {
        super(accountNumber, balance, password, governmentShare, owner);
        if (!Double.isFinite(monthlyInterestRate) || monthlyInterestRate < 0) {
            throw new InvalidAccountException("Interest rate must be zero or greater.");
        }
        this.monthlyInterestRate = monthlyInterestRate;
    }

    public double getMonthlyInterestRate() {
        return monthlyInterestRate;
    }

    public double getWithdrawalLimit() {
        return withdrawalLimit;
    }

    @Override
    protected double getDailyWithdrawalLimit() {
        return withdrawalLimit;
    }

    @Override
    protected double calculateInterest() {
        return getBalance() * monthlyInterestRate / 100.0;
    }

    @Override
    public boolean withdraw(double amount) {
        return super.withdraw(amount);
    }

    @Override
    public AccountType getAccountType() {
        return AccountType.LONG_TERM_ACCOUNT;
    }
}
