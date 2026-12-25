package org.example.bankSystem.model;

public class AdminManagment {

    private static final Admin admin =
            new Admin("System", "Admin", "admin", "1234");

    public static boolean login(String username, String password) {
        return admin.matchesCredentials(username, password);
    }


    public static boolean changePassword(
            String oldPassword,
            String newPassword,
            String repeatNewPassword
    ) {
        return admin.changePassword(
                oldPassword, newPassword, repeatNewPassword
        );
    }

}
