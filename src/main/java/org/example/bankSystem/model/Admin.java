package org.example.bankSystem.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Admin extends User {
    private String username;
    private String password;

    public Admin(String firstName, String lastName, String username, String password) {
        super(firstName, lastName);
        this.username = username;
        this.password = password;
    }

}
