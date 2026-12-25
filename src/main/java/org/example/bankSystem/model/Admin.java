package org.example.bankSystem.model;

import lombok.Getter;
import lombok.Setter;
import lombok.AccessLevel;


@Getter
@Setter
public class Admin extends User {
    private String username;

    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    private String password;

    public Admin(String firstName, String lastName,
                 String username, String password) {
        super(firstName, lastName, username, password);
    }

    public boolean changePassword(
            String oldPassword,
            String newPassword,
            String repeatNewPassword
    ) {
        if (newPassword == null || !newPassword.equals(repeatNewPassword)) {
            return false;
        }

        return updatePassword(oldPassword, newPassword);
    }


    public boolean matchesCredentials(String username, String password) {
        return username != null && password != null
                && username.equals(this.username)
                && password.equals(this.password);
    }

}
