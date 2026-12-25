package org.example.bankSystem;

import data.AccountStore;
import data.MemberStore;
import menu.AdminMenu;
import menu.MemberMenu;
import model.Account;
import model.GharzolHasaneAccount;
import model.LongTermAccount;
import model.Member;
import model.ShortTermAccount;

import java.util.Scanner;

public class BankApplication {
    private static final Scanner scanner = new Scanner(System.in);
    private static long nextAccountNumber = 1000000000000000L;

    public static void main(String[] args) {
        while (true) {
            showMainMenu();
        }
    }

    private static void showMainMenu() {
        System.out.println("\n*** MAIN MENU ***");
        System.out.println("1. Login as admin");
        System.out.println("2. Login as member");
        System.out.println("3. Register member");
        System.out.println("4. Exit");

        int item = readInt("Choose an option: ");
        switch (item) {
            case 1 -> new AdminMenu(scanner);
            case 2 -> new MemberMenu(scanner);
            case 3 -> registerMember();
            case 4 -> System.exit(0);
            default -> System.out.println("Invalid operation.");
        }
    }

    private static void registerMember() {
        System.out.println("\n*** REGISTER MEMBER ***");
        String firstName = readString("First name: ");
        String lastName = readString("Last name: ");
        int birthYear = readInt("Birth year: ");
        String gender = readString("Gender: ");
        String username = readString("Username: ");
        String password = readString("Password: ");
        double balance = readDouble("Opening balance: ");

        Member member = new Member(firstName, lastName, birthYear, gender, username, password);
        if (!MemberStore.addMember(member)) {
            System.out.println("Username already exists.");
            return;
        }

        Account account = createAccount(member, balance);
        if (account == null) {
            MemberStore.removeMember(member);
            System.out.println("Account creation failed.");
            return;
        }

        member.addAccount(account);
        AccountStore.addAccount(account);
        System.out.println("Registration successful.");
        System.out.println("Account number: " + account.getAccountNumber());
    }

    private static Account createAccount(Member member, double balance) {
        System.out.println("1. Short-term");
        System.out.println("2. Long-term");
        System.out.println("3. Gharzolhasane");

        int type = readInt("Account type: ");
        String accountNumber = generateAccountNumber();
        String password = readString("Account password: ");

        return switch (type) {
            case 1 -> {
                double rate = readDouble("Daily interest rate (%): ");
                yield new ShortTermAccount(accountNumber, balance, password, 0.2, member, rate);
            }
            case 2 -> {
                double rate = readDouble("Monthly interest rate (%): ");
                yield new LongTermAccount(accountNumber, balance, password, 0.2, member, rate);
            }
            case 3 -> new GharzolHasaneAccount(accountNumber, balance, password, 0.0, member);
            default -> null;
        };
    }

    private static String generateAccountNumber() {
        String number;
        do {
            number = String.format("%016d", nextAccountNumber++);
        } while (AccountStore.findAccountByNumber(number) != null);
        return number;
    }

    private static String readString(String message) {
        System.out.print(message);
        return scanner.hasNextLine() ? scanner.nextLine().trim() : "";
    }

    private static int readInt(String message) {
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

    private static double readDouble(String message) {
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
