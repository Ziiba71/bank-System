package org.example.bankSystem.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShortTermAccount extends Account {
    private double dailyInterestRate;
    private final double withdrawalLimit = 1000.0;

    public ShortTermAccount(
            double balance,
            String cardNumber,
            String password,
            User owner,
            double dailyInterestRate,
            double governmentShare
    ) {
        super(balance, cardNumber, password, owner, governmentShare);
        this.dailyInterestRate = dailyInterestRate;
    }

    @Override
    protected double getDailyWithdrawalLimit() {
        return withdrawalLimit;
    }

    @Override
    protected double calculateInterest() {
        return getBalance() * (dailyInterestRate / 100.0);
    }

    @Override
    public boolean deposit(double amount) {
        return depositToBalance(amount);
    }

    @Override
    public boolean withdraw(double amount) {
        return withdrawFromBalance(amount);
    }

}
