package club.app;

import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {

    private static void freez(Membership member, int days) {
        if (member instanceof Freezable) {
            Freezable freezable = (Freezable) member;
            try {
                freezable.freeze(days);
                System.out.println(member.getName() + ": frozen " + days + " day(s)");
            } catch (FreezeLimitException e) {
                System.out.println(member.getName() + ": " + e.getMessage());
            }
        } else {
            System.out.println(member.getName() + ": freezing not available for " + member.type());
        }
    }

    public static void main(String[] args) {
        double totalFees = 0.0;
        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (Membership m : members) {
            System.out.println("Created: " + m.receipt());
        }

        try {
            Membership m1 = new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        freez(members[2], 20);
        freez(members[2], 15);
        freez(members[3], 30);
        freez(members[0], 10);

        for (Membership m : members) {
            totalFees += m.totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println(String.format("Total fees: Rs. %.2f", totalFees));
    }
}
