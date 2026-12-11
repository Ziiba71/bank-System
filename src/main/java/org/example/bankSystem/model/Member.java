package org.example.bankSystem.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Member extends User {
    private String username;
    private String password;
    private Account account;

    public Member(String firstName, String lastName, String username, String password, double openingBalance) {
        setFirstName(firstName);
        setLastName(lastName);
        this.username = username;
        this.password = password;
    }

    public boolean passwordMatches(String enteredPassword) {
        return this.password != null && this.password.equals(enteredPassword);
    }
}
