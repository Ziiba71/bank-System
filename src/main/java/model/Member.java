package model;

import java.util.ArrayList;
import java.util.List;

public class Member extends User {
    private final List<Account> accounts = new ArrayList<>();

    public Member(String firstName, String lastName, int birthYear, String gender,
                  String username, String password) {
        super(firstName, lastName, birthYear, gender, username, password);
    }

    public void addAccount(Account account) {
        if (account != null && !accounts.contains(account)) {
            accounts.add(account);
        }
    }

    public void removeAccount(Account account) {
        accounts.remove(account);
    }

    public List<Account> getAccounts() {
        return List.copyOf(accounts);
    }

    public Account getPrimaryAccount() {
        return accounts.isEmpty() ? null : accounts.get(0);
    }
}
