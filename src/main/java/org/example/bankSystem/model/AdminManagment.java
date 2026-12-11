package org.example.bankSystem.model;

public class AdminManagment {

    private static final Admin admin =
            new Admin("System", "Admin", "admin", "1234");

    public static boolean login(String username, String password) {
        if (username == null || password == null) {
            return false;
        }

        return username.equals(admin.getUsername())
                && password.equals(admin.getPassword());
    }

    public static boolean changePassword(
            String oldPassword,
            String newPassword,
            String repeatNewPassword
    )
    {
        if (oldPassword == null || newPassword == null || repeatNewPassword == null) {
            return false;
        }

        if (!oldPassword.equals(admin.getPassword())) {
            return false;
        }

        if (!newPassword.equals(repeatNewPassword)) {
            return false;
        }

        if (newPassword.length() < 4) {
            return false;
        }

        admin.setPassword(newPassword);
        return true;
    }
}
