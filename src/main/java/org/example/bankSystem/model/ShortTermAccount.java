package org.example.bankSystem.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ShortTermAccount extends Account {
    private double dailyInterestRate;
    private final double withdrawalLimit = 1000.0;

    public ShortTermAccount(double balance, String cardNumber, String password, User owner, double dailyInterestRate) {
        super(balance, cardNumber, password, owner);
        this.dailyInterestRate = dailyInterestRate;
    }
}
