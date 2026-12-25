package model;

public class Admin extends User {
    public Admin(String firstName, String lastName, int birthYear, String gender,
                 String username, String password) {
        super(firstName, lastName, birthYear, gender, username, password);
    }

    public boolean changePassword(String oldPassword, String newPassword, String repeatPassword) {
        if (newPassword == null || !newPassword.equals(repeatPassword)) {
            return false;
        }
        return updatePassword(oldPassword, newPassword);
    }
}
