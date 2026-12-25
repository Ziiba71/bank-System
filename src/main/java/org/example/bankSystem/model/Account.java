package org.example.bankSystem.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

import java.util.Objects;
import lombok.AccessLevel;


@Getter
@Setter

public abstract class Account {

    @Setter(AccessLevel.NONE)
    private double balance;

    private final double governmentShare;
    private String cardNumber;
    private String password;
    private User owner;
    private LocalDate lastWithdrawalDate;

    private double withdrawnToday;

    public Account(
            double balance,
            String cardNumber,
            String password,
            User owner,
            double governmentShare
    ) {
        if (!Double.isFinite(governmentShare)
                || governmentShare < 0
                || governmentShare > 1) {
            throw new IllegalArgumentException(
                    "Government share must be between 0 and 1"
            );
        }

        this.balance = balance;
        this.cardNumber = cardNumber;
        this.password = password;
        this.owner = owner;
        this.governmentShare = governmentShare;

    }


    protected abstract double getDailyWithdrawalLimit();
    protected abstract double calculateInterest();


    public boolean canReceiveDeposit() {
        return true;
    }
    public final boolean canDeposit(double amount) {
        if (!canReceiveDeposit()
                || !Double.isFinite(amount)
                || amount <= 0) {
            return false;
        }

        double newBalance = balance + amount;
        return Double.isFinite(newBalance) && newBalance > balance;
    }

    public boolean applyInterest() {
        double interest = calculateInterest();

        if (!Double.isFinite(interest) || interest <= 0) {
            return false;
        }

        double newBalance = balance + interest;

        if (!Double.isFinite(newBalance) || newBalance <= balance) {
            return false;
        }

        balance = newBalance;
        return true;
    }
    public abstract boolean deposit(double amount);

    public abstract boolean withdraw(double amount);

    protected boolean depositToBalance(double amount) {
        if (!canDeposit(amount)) {
            return false;
        }

        balance += amount;
        return true;
    }


    protected boolean withdrawFromBalance(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        if (!Double.isFinite(balance) || amount > balance) {
            return false;
        }

        LocalDate today = LocalDate.now();

        double withdrawnToday = 0;
        if (today.equals(lastWithdrawalDate)) {
            withdrawnToday = this.withdrawnToday;
        }

        double totalAfterWithdrawal = withdrawnToday + amount;
        if (totalAfterWithdrawal > getDailyWithdrawalLimit()) {
            return false;
        }

        balance -= amount;
        lastWithdrawalDate = today;
        this.withdrawnToday = totalAfterWithdrawal;

        return true;
    }

    public final boolean deductGovernmentShare() {
        double deductionRate = governmentShare + 0.01;
        double deduction = balance * deductionRate;

        if (!Double.isFinite(deduction) || deduction > balance) {
            return false;
        }

        balance -= deduction;
        return true;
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
