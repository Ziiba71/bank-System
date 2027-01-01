package menu;

import data.AccountStore;
import model.Account;
import model.Admin;

import java.util.Scanner;

public class AdminMenu {
    private static final Admin ADMIN = new Admin(
            "System", "Admin", 0, "UNKNOWN", "admin", "1234"
    );

    private final Scanner scanner;

    public AdminMenu(Scanner scanner) {
        this.scanner = scanner;
        handleLogin();
    }

    private void handleLogin() {
        String username = readString("Enter admin username: ");
        String password = readString("Enter admin password: ");
        if (!ADMIN.matchesCredentials(username, password)) {
            System.out.println("Invalid admin username or password.");
            return;
        }
        System.out.println("Login successful.");
        show();
    }

    private void show() {
        while (true) {
            System.out.println("\n*** ADMIN MENU ***");
            System.out.println("1. List all accounts");
            System.out.println("2. Remove account");
            System.out.println("3. Change password");
            System.out.println("4. Back to main menu");
            int item = readInt("Choose an option: ");
            switch (item) {
                case 1 -> listAccounts();
                case 2 -> removeAccount();
                case 3 -> changePassword();
                case 4 -> { return; }
                default -> showInvalidOperation();
            }
        }
    }

    private void showInvalidOperation() {
        System.out.println("Invalid operation.");
    }

    private void listAccounts() {
        if (AccountStore.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }
        for (Account account : AccountStore.getAccounts()) {
            System.out.println("-------------------------");
            account.printInfo();
            System.out.println("Account type: " + account.getAccountType());
        }
    }

    private void removeAccount() {
        String accountNumber = readString("Enter account number to remove: ");
        System.out.println(AccountStore.removeAccount(accountNumber)
                ? "Account removed successfully."
                : "Account does not exist.");
    }

    private void changePassword() {
        String oldPassword = readString("Current password: ");
        String newPassword = readString("New password: ");
        String repeatPassword = readString("Repeat new password: ");
        System.out.println(ADMIN.changePassword(oldPassword, newPassword, repeatPassword)
                ? "Password changed successfully."
                : "Password change failed.");
    }

    private String readString(String message) {
        System.out.print(message);
        return scanner.hasNextLine() ? scanner.nextLine().trim() : "";
    }

    private int readInt(String message) {
        while (true) {
            System.out.print(message);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            }
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }
            System.out.println("Enter a valid number.");
        }
    }
}
