package org.example.bankSystem.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class LongTermAccount extends Account {
    private double monthlyInterestRate;
    private final double withdrawalLimit = 100.0;

    public LongTermAccount(
            double balance,
            String cardNumber,
            String password,
            User owner,
            double monthlyInterestRate,
            double governmentShare
    ) {
        super(balance, cardNumber, password, owner, governmentShare);
        this.monthlyInterestRate = monthlyInterestRate;
    }

    @Override
    protected double getDailyWithdrawalLimit() {
        return withdrawalLimit;
    }

    @Override
    protected double calculateInterest() {
        return getBalance() * (monthlyInterestRate / 100.0);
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
