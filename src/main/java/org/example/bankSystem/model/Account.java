package org.example.bankSystem.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

import java.util.Objects;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Account {
    private double balance;
    private String cardNumber;
    private String password;
    private User owner;
    private LocalDate lastWithdrawalDate;

    private double withdrawnToday;

    public Account(double balance, String cardNumber, String password, User owner) {
        this.balance = balance;
        this.cardNumber = cardNumber;
        this.password = password;
        this.owner = owner;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Double.compare(account.balance, balance) == 0 && Objects.equals(cardNumber, account.cardNumber) && Objects.equals(password, account.password) && Objects.equals(owner, account.owner);
    }

    @Override
    public int hashCode() {
        return Objects.hash(balance, cardNumber, password, owner);
    }

    @Override
    public String toString() {
        return "Account{" +
                "balance=" + balance +
                ", cardNumber='" + cardNumber + '\'' +
                ", password='" +"[hidden]" +'\'' +
                ", owner=" + owner +
                '}';
    }
}
