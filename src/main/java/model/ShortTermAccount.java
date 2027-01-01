package model;

import enums.AccountType;
import exception.InvalidAccountException;

public class ShortTermAccount extends Account {
    private final double dailyInterestRate;
    private final double withdrawalLimit = 1000.0;

    public ShortTermAccount(String accountNumber, double balance, String password,
                            double governmentShare, Member owner, double dailyInterestRate) {
        super(accountNumber, balance, password, governmentShare, owner);
        if (!Double.isFinite(dailyInterestRate) || dailyInterestRate < 0) {
            throw new InvalidAccountException("Interest rate must be zero or greater.");
        }
        this.dailyInterestRate = dailyInterestRate;
    }

    public double getDailyInterestRate() {
        return dailyInterestRate;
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
        return getBalance() * dailyInterestRate / 100.0;
    }

    @Override
    public boolean withdraw(double amount) {
        return super.withdraw(amount);
    }

    @Override
    public AccountType getAccountType() {
        return AccountType.SHORT_TERM_ACCOUNT;
    }
}
