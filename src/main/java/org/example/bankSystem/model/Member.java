package org.example.bankSystem.model;

import lombok.Getter;
import lombok.Setter;
import lombok.AccessLevel;

@Getter
@Setter
public class Member extends User {
    private String username;
    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    private String password;

    private Account account;

    public Member(String firstName, String lastName,
                  String username, String password) {
        super(firstName, lastName, username, password);
    }



    public boolean matchesCredentials(String username, String password) {
        return username != null && password != null
                && username.equals(this.username)
                && password.equals(this.password);
    }

}
