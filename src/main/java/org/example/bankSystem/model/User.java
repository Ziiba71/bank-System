package org.example.bankSystem.model;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class User extends BasePersonInfo{
    private String username;
    private String password;

    public boolean matchesCredentials(String username, String password) {
        return username != null && password != null
                && username.equals(this.username)
                && password.equals(this.password);
    }

    public User(String firstName, String lastName,
                String username, String password) {
        super(firstName, lastName);
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }
    protected boolean updatePassword(String oldPassword, String newPassword) {
        if (oldPassword == null || newPassword == null
                || !oldPassword.equals(password)
                || newPassword.length() < 4) {
            return false;
        }

        password = newPassword;
        return true;
    }



}
