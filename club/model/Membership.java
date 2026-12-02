package club.model;
public abstract class Membership {
    private final String id;
    private final String name;
    protected int months;
    private static int count = 0;
    public Membership(String name, int months) {
        if (months < 1 || months > 24) {
            throw new InvalidDurationException(
                    "Invalid duration:" + months);
        }
        count++;
        this.id = String.format("FC%03d", count);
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
        return id + " " + name + " " + type() + " " + months + "months Rs. " + totalFee();
    }

    public static int getCreated() {
        return count;
    }
}
