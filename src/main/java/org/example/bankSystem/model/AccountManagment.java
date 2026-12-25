package org.example.bankSystem.model;

import java.time.LocalDate;

public class AccountManagment {

    public boolean deposit(Account account, double amount) {
        if (account == null) {
            return false;
        }

        return account.deposit(amount);
    }

    public boolean withdraw(Account account, double amount) {
        if (account == null) {
            return false;
        }

        return account.withdraw(amount);
    }


    public boolean applyInterest(Account account) {
        if (account == null) {
            return false;
        }

        return account.applyInterest();
    }


    public boolean transfer(Account sourceAccount, Account targetAccount, double amount) {
        if (sourceAccount == null || targetAccount == null
                || sourceAccount == targetAccount
                || !Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        if (!targetAccount.canDeposit(amount)) {
            return false;
        }

        if (!sourceAccount.withdraw(amount)) {
            return false;
        }

        return targetAccount.deposit(amount);
    }


    public void printAccountInfo(Account account) {
        if (account == null) {
            System.out.println("No account data available.");
            return;
        }

        System.out.println("\n--- Account Details ---");
        if (account.getOwner() != null) {
            System.out.println("Owner: " + account.getOwner().getFirstName() + " " + account.getOwner().getLastName());
        }
        System.out.println("Card Number: " + account.getCardNumber());
        System.out.println("Current Balance: " + account.getBalance());

        if (account instanceof ShortTermAccount) {
            ShortTermAccount shortTerm = (ShortTermAccount) account;
            System.out.println("Account Type: Short-Term");
            System.out.println("Daily Interest Rate: " + shortTerm.getDailyInterestRate() + "%");
            System.out.println("Daily Withdrawal Limit: " + shortTerm.getWithdrawalLimit());
        } else if (account instanceof LongTermAccount) {
            LongTermAccount longTerm = (LongTermAccount) account;
            System.out.println("Account Type: Long-Term");
            System.out.println("Monthly Interest Rate: " + longTerm.getMonthlyInterestRate() + "%");
            System.out.println("Daily Withdrawal Limit: " + longTerm.getWithdrawalLimit());
        } else if (account instanceof GharzolhasaneAccount) {
            System.out.println("Account Type: Gharzolhasane");
            System.out.println("Notice: No interest, deposits or withdrawals allowed.");
        }
    }
}
