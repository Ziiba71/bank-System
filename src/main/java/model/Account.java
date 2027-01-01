package model;

import enums.AccountType;
import exception.InsufficientBalanceException;
import exception.InvalidAccountException;
import exception.LimitExceededException;
import exception.TransactionFailedException;

import java.time.LocalDate;

public abstract class Account {
    private final double governmentShare;
    private final String accountNumber;
    private final String password;
    private final Member owner;
    private double balance;
    private LocalDate lastWithdrawalDate;
    private double withdrawnToday;

    protected Account(String accountNumber, double balance, String password,
                      double governmentShare, Member owner) {
        if (accountNumber == null || !accountNumber.matches("\\d{16}")) {
            throw new InvalidAccountException("Account number must contain 16 digits.");
        }
        if (!Double.isFinite(balance) || balance < 0) {
            throw new InvalidAccountException("Opening balance must be zero or greater.");
        }
        if (password == null || password.isBlank() || owner == null) {
            throw new InvalidAccountException("An account password and owner are required.");
        }
        if (!Double.isFinite(governmentShare) || governmentShare < 0 || governmentShare > 1) {
            throw new InvalidAccountException("Government share must be between 0 and 1.");
        }
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.password = password;
        this.governmentShare = governmentShare;
        this.owner = owner;
    }

    public final String getRawAccountNumber() {
        return accountNumber;
    }

    public final String getAccountNumber() {
        return accountNumber.substring(0, 4) + "-"
                + accountNumber.substring(4, 8) + "-"
                + accountNumber.substring(8, 12) + "-"
                + accountNumber.substring(12, 16);
    }

    public final String getPassword() {
        return password;
    }

    public final Member getOwner() {
        return owner;
    }

    public final double getBalance() {
        return balance;
    }

    public final void setBalance(double balance) {
        if (Double.isFinite(balance) && balance >= 0) {
            this.balance = balance;
        }
    }

    public final double getGovernmentShare() {
        return governmentShare;
    }

    public boolean canDeposit(double amount) {
        return Double.isFinite(amount) && amount > 0
                && Double.isFinite(balance + amount) && balance + amount > balance;
    }

    public boolean deposit(double amount) {
        if (!canDeposit(amount)) {
            throw new TransactionFailedException("Invalid deposit amount or account balance.");
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        return withdrawFromBalance(amount);
    }

    protected final boolean withdrawFromBalance(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new TransactionFailedException("Amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance.");
        }

        LocalDate today = LocalDate.now();
        double todayTotal = today.equals(lastWithdrawalDate) ? withdrawnToday : 0;
        double totalAfterWithdrawal = todayTotal + amount;
        if (totalAfterWithdrawal > getDailyWithdrawalLimit()) {
            throw new LimitExceededException("Daily withdrawal limit exceeded.");
        }

        balance -= amount;
        lastWithdrawalDate = today;
        withdrawnToday = totalAfterWithdrawal;
        return true;
    }

    public boolean applyInterest() {
        double interest = calculateInterest();
        if (!Double.isFinite(interest) || interest <= 0 || !Double.isFinite(balance + interest)) {
            return false;
        }
        balance += interest;
        return true;
    }

    public final boolean deductGovernmentShare() {
        double deduction = balance * (governmentShare + 0.01);
        if (!Double.isFinite(deduction) || deduction < 0 || deduction > balance) {
            return false;
        }
        balance -= deduction;
        return true;
    }

    protected abstract double getDailyWithdrawalLimit();

    protected abstract double calculateInterest();

    public abstract AccountType getAccountType();

    public void printInfo() {
        System.out.println("Account number: " + getAccountNumber());
        System.out.println("Balance: " + balance);
        System.out.println("Government share: " + governmentShare * 100 + "%");
        System.out.println("Owner: " + owner.getFirstName() + " " + owner.getLastName());
    }
}
