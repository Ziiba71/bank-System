package org.example.bankSystem.model;

public class MemberManagement {

    private Member[] members = new Member[5000];
    private int memberCount = 0;

    public Member register(String firstName, String lastName,
                           String username, String password) {


        for (int i = 0; i < memberCount; i++) {
            if (members[i] != null && username != null && username.equals(members[i].getUsername())) {
                System.out.println("Username already exists");
                return null;
            }
        }

        if (memberCount == members.length) {
            System.out.println("Member list is full");
            return null;
        }

        Member member = new Member(firstName, lastName, username, password);



        members[memberCount] = member;
        memberCount++;

        return member;
    }

    public Member login(String username, String password) {
        for (int i = 0; i < memberCount; i++) {
            Member member = members[i];

            if (member != null && member.matchesCredentials(username, password)) {
                return member;
            }
        }

        return null;
    }


    public Account findAccountByCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.isBlank()) {
            return null;
        }

        for (Member member : members) {
            if (member == null) {
                continue;
            }

            Account account = member.getAccount();
            if (account != null && cardNumber.equals(account.getCardNumber())) {
                return account;
            }
        }

        return null;
    }
}
