package org.example.bankSystem;

import org.example.bankSystem.model.Account;
import org.example.bankSystem.model.AccountManagment;
import org.example.bankSystem.model.AdminManagment;
import org.example.bankSystem.model.GharzolhasaneAccount;
import org.example.bankSystem.model.LongTermAccount;
import org.example.bankSystem.model.Member;
import org.example.bankSystem.model.MemberManagement;
import org.example.bankSystem.model.ShortTermAccount;

import java.util.Scanner;

public class BankApplication {

    private static final AdminManagment adminManagment = new AdminManagment();
    private static final MemberManagement memberManagement = new MemberManagement();
    private static final AccountManagment accountManagment = new AccountManagment();

    private static int nextCardNumber = 1000;



    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Account testAccount = new ShortTermAccount(
                1000.0, "TEST-1", "1234", null, 2.0, 0.2
        );

        boolean result = testAccount.deductGovernmentShare();

        System.out.println("Deduction successful: " + result);
        System.out.println("Balance after deduction: " + testAccount.getBalance());

        showMainMenu(scanner);
    }

    private static void showMainMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n*** Bank Menu ***");
            System.out.println("1. Admin login");
            System.out.println("2. Member login");
            System.out.println("3. Register member");
            System.out.println("4. Exit");
            System.out.print("Please choose an item: ");

            if (!scanner.hasNextLine()) {
                return;
            }

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> adminLoginFlow(scanner);
                case "2" -> memberLogin(scanner);
                case "3" -> registerMemberFlow(scanner);
                case "4" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void adminLoginFlow(Scanner scanner) {
        System.out.println("\n--- Admin Login ---");

        System.out.print("Enter admin username: ");
        String username = scanner.nextLine();

        System.out.print("Enter admin password: ");
        String password = scanner.nextLine();

        if (adminManagment.login(username, password)) {
            System.out.println("Welcome, administrator!");
            showAdminMenu(scanner);
        } else {
            System.out.println("Invalid admin username or password.");
        }
    }

    private static void showAdminMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Change password");
            System.out.println("0. Back to main menu");
            System.out.print("Please choose an item: ");

            if (!scanner.hasNextLine()) {
                return;
            }

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> changePasswordFlow(scanner);
                case "0" -> {
                    System.out.println("Returning to main menu...");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void changePasswordFlow(Scanner scanner) {
        System.out.println("\n--- Change Password ---");

        System.out.print("Enter current password: ");
        String oldPassword = scanner.nextLine();

        System.out.print("Enter new password: ");
        String newPassword = scanner.nextLine();

        System.out.print("Repeat new password: ");
        String repeatNewPassword = scanner.nextLine();


        if (!newPassword.equals(repeatNewPassword)) {
            System.out.println("New passwords do not match.");
            return;
        }

        if (AdminManagment.changePassword(oldPassword, newPassword, repeatNewPassword)) {
            System.out.println("Password changed successfully.");
        } else {
            System.out.println("Password change failed. Check your current password or ensure new password has at least 4 characters.");
        }
    }


    private static void memberLogin(Scanner scanner) {
        System.out.println("\n--- Member Login ---");

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        Member member = memberManagement.login(username, password);

        if (member == null) {
            System.out.println("Invalid username or password!");
            return;
        }

        System.out.println("Welcome, " + member.getFirstName() + "!");
        showMemberMenu(scanner, member);
    }

    private static void registerMemberFlow(Scanner scanner) {
        System.out.println("\n--- Register Member ---");

        System.out.print("First name: ");
        String firstName = scanner.nextLine();

        System.out.print("Last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        double openingBalance = readNumber(scanner, "Opening balance: ");
        if (!Double.isFinite(openingBalance) || openingBalance < 0) {
            System.out.println("Enter a valid opening balance of zero or more.");
            return;
        }

        System.out.println("\nSelect Account Type:");
        System.out.println("1. Short-term (Daily interest, 1000 limit)");
        System.out.println("2. Long-term (Monthly interest, 100 limit)");
        System.out.println("3. Gharzolhasane (No deposit/withdraw, no interest)");
        System.out.print("Choice: ");

        if (!scanner.hasNextLine()) {
            return;
        }

        String typeChoice = scanner.nextLine().trim();
        Account account;
        String cardNumber;

        String cardPassword = password;
        double governmentShare = 0.2;



            switch (typeChoice) {
            case "1" -> {
                double rate = readNumber(scanner, "Enter daily interest rate (%): ");
                if (!Double.isFinite(rate) || rate < 0) {
                    System.out.println("Enter a valid interest rate of zero or more.");
                    return;
                }
                cardNumber = generateCardNumber();
                account = new ShortTermAccount(
                        openingBalance, cardNumber, cardPassword, null, rate, governmentShare
                );

            }
            case "2" -> {
                double rate = readNumber(scanner, "Enter monthly interest rate (%): ");
                if (!Double.isFinite(rate) || rate < 0) {
                    System.out.println("Enter a valid interest rate of zero or more.");
                    return;
                }
                cardNumber = generateCardNumber();
                account = new LongTermAccount(
                        openingBalance, cardNumber, cardPassword, null, rate, governmentShare
                );

            }
            case "3" -> {
                cardNumber = generateCardNumber();

                account = new GharzolhasaneAccount(
                        openingBalance, cardNumber, cardPassword, null, governmentShare
                );

            }
            default -> {
                System.out.println("Invalid account type.");
                return;
            }
        }

        Member member = memberManagement.register(
                firstName, lastName, username, password
        );


        if (member == null) {
            System.out.println("Registration failed.");
            return;
        }

        account.setOwner(member);
        member.setAccount(account);
        System.out.println("Registration successful! Account created with Card: " + cardNumber);
    }

    private static void showMemberMenu(Scanner scanner, Member member) {
        Account account = member.getAccount();

        if (account == null) {
            System.out.println("No account is linked to this member.");
            return;
        }

        while (true) {
            System.out.println("\n--- Member Menu ---");
            System.out.println("1. Show account balance");
            System.out.println("2. Show account info");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Apply interest");
            System.out.println("6. Transfer money");
            System.out.println("0. Logout");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextLine()) {
                return;
            }

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> System.out.println("Balance: " + account.getBalance());
                case "2" -> accountManagment.printAccountInfo(account);
                case "3" -> {
                    double amount = readTransactionAmount(scanner);
                    if (amount > 0) {
                        if (accountManagment.deposit(account, amount)) {
                            System.out.println("Deposit successful. New balance: " + account.getBalance());
                        } else {
                            System.out.println("Deposit failed.");
                        }
                    }
                }
                case "4" -> {
                    double amount = readTransactionAmount(scanner);
                    if (amount > 0) {
                        if (accountManagment.withdraw(account, amount)) {
                            System.out.println("Withdrawal successful. New balance: " + account.getBalance());
                        } else {
                            System.out.println("Withdrawal failed.");
                        }
                    }
                }
                case "5" -> {
                    if (accountManagment.applyInterest(account)) {
                        System.out.println("New balance after interest: " + account.getBalance());
                    } else {
                        System.out.println("Interest was not applied.");
                    }
                }
                case "6" -> transferFlow(scanner, account);
                case "0" -> {
                    System.out.println("Logged out.");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void transferFlow(Scanner scanner, Account sourceAccount) {
        System.out.print("Enter destination card number: ");
        if (!scanner.hasNextLine()) {
            return;
        }

        String cardNumber = scanner.nextLine().trim();
        Account targetAccount = memberManagement.findAccountByCardNumber(cardNumber);

        if (targetAccount == null) {
            System.out.println("Destination account not found.");
            return;
        }

        if (sourceAccount == targetAccount) {
            System.out.println("Choose a different destination account.");
            return;
        }

        double amount = readTransactionAmount(scanner);
        if (amount <= 0) {
            return;
        }

        if (accountManagment.transfer(sourceAccount, targetAccount, amount)) {
            System.out.println("Transfer successful. New balance: " + sourceAccount.getBalance());
        } else {
            System.out.println("Transfer failed.");
        }
    }

    private static double readTransactionAmount(Scanner scanner) {
        double amount = readNumber(scanner, "Enter amount: ");

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Enter a valid amount greater than zero.");
            return 0;
        }

        return amount;
    }

    private static double readNumber(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            return Double.NaN;
        }

        Scanner numberScanner = new Scanner(scanner.nextLine());
        double value = Double.NaN;

        if (numberScanner.hasNextDouble()) {
            value = numberScanner.nextDouble();
            if (numberScanner.hasNext()) {
                value = Double.NaN;
            }
        }

        numberScanner.close();
        return value;
    }

    private static String generateCardNumber() {
        String cardNumber;
        do {
            cardNumber = "CARD-" + nextCardNumber;
            nextCardNumber++;
        } while (memberManagement.findAccountByCardNumber(cardNumber) != null);

        return cardNumber;
    }
}
