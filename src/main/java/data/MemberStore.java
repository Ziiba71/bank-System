package data;

import model.Member;

import java.util.ArrayList;
import java.util.List;

public final class MemberStore {
    private static final List<Member> MEMBERS = new ArrayList<>();

    private MemberStore() {
    }

    public static boolean addMember(Member member) {
        if (member == null || findByUsername(member.getUsername()) != null) {
            return false;
        }
        MEMBERS.add(member);
        return true;
    }

    public static void removeMember(Member member) {
        MEMBERS.remove(member);
    }

    public static Member findByUsername(String username) {
        for (Member member : MEMBERS) {
            if (member.getUsername().equals(username)) {
                return member;
            }
        }
        return null;
    }

    public static Member login(String username, String password) {
        Member member = findByUsername(username);
        return member != null && member.matchesCredentials(username, password) ? member : null;
    }

    public static List<Member> getMembers() {
        return List.copyOf(MEMBERS);
    }
}
