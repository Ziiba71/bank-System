package org.example.bankSystem.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class LongTermAccount extends Account {
    private double monthlyInterestRate;
    private final double withdrawalLimit = 100.0;

    public LongTermAccount(double balance, String cardNumber, String password, User owner, double monthlyInterestRate) {
        super(balance, cardNumber, password, owner);
        this.monthlyInterestRate = monthlyInterestRate;
    }
}
