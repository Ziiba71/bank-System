package model;

public class User extends BasePersonInfo {
    private final String username;
    private String password;

    public User(String firstName, String lastName, int birthYear, String gender,
                String username, String password) {
        super(firstName, lastName, birthYear, gender);
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public boolean matchesCredentials(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    protected boolean updatePassword(String oldPassword, String newPassword) {
        if (oldPassword == null || newPassword == null
                || !oldPassword.equals(password) || newPassword.length() < 4) {
            return false;
        }
        password = newPassword;
        return true;
    }
}
