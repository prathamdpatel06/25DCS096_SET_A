package club.model;

public class PremiumMembership extends Membership implements Freezable {
    private int frozenDays = 0;

    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    public PremiumMembership(String name) {
        this(name, 1);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    protected double monthlyFee() {
        return 2500.0;
    }

    @Override
    public double totalFee() {
        double total = super.totalFee();
        if (getMonths() >= 6) {
            total = total - ((total * 10.0) / 100.0);
        }
        return total;
    }

    @Override
    public void freeze(int days) throws FreezeLimitException {
        if (frozenDays + days <= MAX_FREEZE_DAYS) {
            frozenDays += days;
        } else {
            int left = MAX_FREEZE_DAYS - frozenDays;
            throw new FreezeLimitException("Freeze limit exceeded: only " + left + " day(s) left");
        }
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }
}
