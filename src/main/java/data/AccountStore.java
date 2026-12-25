package data;

import model.Account;

import java.util.ArrayList;
import java.util.List;

public final class AccountStore {
    private static final List<Account> ACCOUNTS = new ArrayList<>();

    private AccountStore() {
    }

    public static void addAccount(Account account) {
        ACCOUNTS.add(account);
    }

    public static boolean removeAccount(String accountNumber) {
        Account account = findAccountByNumber(accountNumber);
        if (account == null) {
            return false;
        }
        if (account.getOwner() != null) {
            account.getOwner().removeAccount(account);
        }
        return ACCOUNTS.remove(account);
    }

    public static Account findAccountByNumber(String accountNumber) {
        if (accountNumber == null) {
            return null;
        }
        for (Account account : ACCOUNTS) {
            if (account.getRawAccountNumber().equals(accountNumber)
                    || account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    public static List<Account> getAccounts() {
        return List.copyOf(ACCOUNTS);
    }

    public static boolean isEmpty() {
        return ACCOUNTS.isEmpty();
    }
}
