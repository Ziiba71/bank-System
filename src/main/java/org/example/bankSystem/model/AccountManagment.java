package org.example.bankSystem.model;

import java.time.LocalDate;

public class AccountManagment {

    public boolean deposit(Account account, double amount) {
        if (account == null || amount <= 0) {
            return false;
        }

        // قانون: در حساب قرض‌الحسنه امکان واریز وجود ندارد
        if (account instanceof GharzolhasaneAccount) {
            System.out.println("Deposit is not allowed for Gharzolhasane account.");
            return false;
        }

        account.setBalance(account.getBalance() + amount);
        return true;
    }

    public boolean withdraw(Account account, double amount) {
        if (account == null || !Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        if (account instanceof GharzolhasaneAccount) {
            System.out.println("Withdrawal is not allowed for this account.");
            return false;
        }

        double balance = account.getBalance();
        if (!Double.isFinite(balance) || balance < amount) {
            return false;
        }

        LocalDate today = LocalDate.now();
        double withdrawnToday = 0;
        if (today.equals(account.getLastWithdrawalDate())) {
            withdrawnToday = account.getWithdrawnToday();
        }

        double totalAfterWithdrawal = withdrawnToday + amount;
        if (totalAfterWithdrawal > getDailyWithdrawalLimit(account)) {
            System.out.println("Daily withdrawal limit exceeded.");
            return false;
        }

        account.setBalance(balance - amount);
        account.setLastWithdrawalDate(today);
        account.setWithdrawnToday(totalAfterWithdrawal);
        return true;
    }

    private double getDailyWithdrawalLimit(Account account) {
        if (account instanceof ShortTermAccount) {
            ShortTermAccount shortTerm = (ShortTermAccount) account;
            return shortTerm.getWithdrawalLimit();
        }

        if (account instanceof LongTermAccount) {
            LongTermAccount longTerm = (LongTermAccount) account;
            return longTerm.getWithdrawalLimit();
        }

        return Double.POSITIVE_INFINITY;
    }

    public boolean applyInterest(Account account) {
        if (account == null) {
            return false;
        }

        // حساب قرض‌الحسنه سود ندارد
        if (account instanceof GharzolhasaneAccount) {
            System.out.println("Gharzolhasane account does not have interest.");
            return false;
        }

        // محاسبه سود حساب کوتاه‌مدت (روزانه)
        if (account instanceof ShortTermAccount) {
            ShortTermAccount shortTerm = (ShortTermAccount) account;
            double interest = shortTerm.getBalance() * (shortTerm.getDailyInterestRate() / 100.0);
            shortTerm.setBalance(shortTerm.getBalance() + interest);
            System.out.println("Daily interest added: " + interest);
            return true;
        }

        // محاسبه سود حساب بلندمدت (ماهانه)
        if (account instanceof LongTermAccount) {
            LongTermAccount longTerm = (LongTermAccount) account;
            double interest = longTerm.getBalance() * (longTerm.getMonthlyInterestRate() / 100.0);
            longTerm.setBalance(longTerm.getBalance() + interest);
            System.out.println("Monthly interest added: " + interest);
            return true;
        }

        return false;
    }

    public boolean transfer(Account sourceAccount, Account targetAccount, double amount) {
        if (sourceAccount == null || targetAccount == null
                || sourceAccount == targetAccount
                || !Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        if (targetAccount instanceof GharzolhasaneAccount) {
            System.out.println("The destination account cannot receive deposits.");
            return false;
        }

        double targetBalance = targetAccount.getBalance();
        double newTargetBalance = targetBalance + amount;
        if (!Double.isFinite(newTargetBalance) || newTargetBalance <= targetBalance) {
            return false;
        }

        if (!withdraw(sourceAccount, amount)) {
            return false;
        }

        targetAccount.setBalance(newTargetBalance);
        return true;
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
