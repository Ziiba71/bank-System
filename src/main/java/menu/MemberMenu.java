package menu;

import data.AccountStore;
import data.MemberStore;
import model.Account;
import model.AccountManagement;
import model.Member;

import java.util.Scanner;

public class MemberMenu {
    private final Scanner scanner;
    private final AccountManagement accountManagement = new AccountManagement();

    public MemberMenu(Scanner scanner) {
        this.scanner = scanner;
        handleLogin();
    }

    private void handleLogin() {
        String username = readString("Enter username: ");
        String password = readString("Enter password: ");
        Member member = MemberStore.login(username, password);
        if (member == null) {
            System.out.println("Invalid username or password.");
            return;
        }
        System.out.println("Login successful. Welcome, " + member.getFirstName() + ".");
        show(member);
    }

    private void show(Member member) {
        Account account = member.getPrimaryAccount();
        if (account == null) {
            System.out.println("No account is linked to this member.");
            return;
        }

        while (true) {
            System.out.println("\n*** MEMBER MENU ***");
            System.out.println("1. View balance");
            System.out.println("2. View account info");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Apply interest");
            System.out.println("6. Transfer money");
            System.out.println("7. Back to main menu");
            int item = readInt("Choose an option: ");
            switch (item) {
                case 1 -> System.out.println("Your balance is: " + account.getBalance());
                case 2 -> account.printInfo();
                case 3 -> deposit(account);
                case 4 -> withdraw(account);
                case 5 -> System.out.println(accountManagement.applyInterest(account)
                        ? "Interest applied. New balance: " + account.getBalance()
                        : "Interest was not applied.");
                case 6 -> transfer(account);
                case 7 -> { return; }
                default -> System.out.println("Invalid operation.");
            }
        }
    }

    private void deposit(Account account) {
        double amount = readDouble("Enter amount to deposit: ");
        System.out.println(accountManagement.deposit(account, amount)
                ? "Deposit successful. New balance: " + account.getBalance()
                : "Deposit failed.");
    }

    private void withdraw(Account account) {
        double amount = readDouble("Enter amount to withdraw: ");
        System.out.println(accountManagement.withdraw(account, amount)
                ? "Withdrawal successful. New balance: " + account.getBalance()
                : "Withdrawal failed.");
    }

    private void transfer(Account source) {
        String accountNumber = readString("Enter destination account number: ");
        Account target = AccountStore.findAccountByNumber(accountNumber);
        if (target == null) {
            System.out.println("Destination account not found.");
            return;
        }
        double amount = readDouble("Enter amount to transfer: ");
        System.out.println(accountManagement.transfer(source, target, amount)
                ? "Transfer successful. New balance: " + source.getBalance()
                : "Transfer failed.");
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

    private double readDouble(String message) {
        while (true) {
            System.out.print(message);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine();
                if (Double.isFinite(value)) {
                    return value;
                }
            } else if (scanner.hasNextLine()) {
                scanner.nextLine();
            }
            System.out.println("Enter a valid number.");
        }
    }
}
