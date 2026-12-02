package club.model;

public abstract class Membership 
{
    
    private final String id;
    private final String name;
    private final int months;
    private static int idcount = 0;

    public Membership(String name, int months) {
        if (months < 1 || months > 24) {
            throw new InvalidDurationException("Invalid duration: " + months + " (allowed 1 to 24)");
        }
        idcount++;
        id = String.format("FC%03d",idcount);
        this.name = name;
        this.months = months;
    }

    public Membership(String name) {
        this(name, 1);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMonths() {
        return months;
    }

    public abstract String type();

    protected abstract double monthlyFee();

    public double totalFee() {
        return monthlyFee() * months;
    }

    public String receipt() {
        return id + " " + name + " " + type() + " " + months + " month(s)" + " " + String.format("%.2f",totalFee());
    }

    public static int getCreated() {
        return idcount;
    }
}
