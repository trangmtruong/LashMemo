/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: Fill.java
 * Purpose: A lash extension fill.
 * Date: December 2026
 */
package lashmemo;

/**
 * A lash extension fill. Priced by how many weeks since the last visit.
 *
 * Inheritance: Fill IS-A ExtensionService (which IS-A Service).
 *
 * @author Mia Truong
 */
public class Fill extends ExtensionService {

    /** Longest a client can wait and still get a fill. After this, they need a full set. */
    public static final int MAX_WEEKS = 3;

    /** Weeks since the client's last visit. */
    private int weeksSinceLastVisit;

    /** Price for a fill at 1 week or less. */
    private double oneWeekPrice;

    /** Price for a fill at 2 weeks. */
    private double twoWeekPrice;

    /** Price for a fill at 3 weeks. */
    private double threeWeekPrice;

    /**
     * Creates a fill.
     *
     * @param color               lash color
     * @param lashMap             lash map used
     * @param weeksSinceLastVisit weeks since last visit (up to MAX_WEEKS)
     * @param oneWeekPrice        price at 1 week or less
     * @param twoWeekPrice        price at 2 weeks
     * @param threeWeekPrice      price at 3 weeks
     * @throws IllegalArgumentException if weeks is negative, or past MAX_WEEKS
     *                                  (the client needs a full set instead)
     */
    public Fill(String color, LashMap lashMap, int weeksSinceLastVisit,
                double oneWeekPrice, double twoWeekPrice, double threeWeekPrice) {
        super("Fill", color, lashMap);
        if (weeksSinceLastVisit < 0) {
            throw new IllegalArgumentException("Weeks can't be negative.");
        }
        if (weeksSinceLastVisit > MAX_WEEKS) {
            throw new IllegalArgumentException("It's been more than " + MAX_WEEKS
                    + " weeks, so this client needs a full set instead of a fill.");
        }
        this.weeksSinceLastVisit = weeksSinceLastVisit;
        this.oneWeekPrice = oneWeekPrice;
        this.twoWeekPrice = twoWeekPrice;
        this.threeWeekPrice = threeWeekPrice;
    }

    /**
     * Returns weeks since last visit.
     *
     * @return weeks since last visit
     */
    public int getWeeksSinceLastVisit() {
        return weeksSinceLastVisit;
    }

    /**
     * Calculates the fill price based on weeks since the last visit:
     * 1 week or less, 2 weeks, or 3 weeks.
     *
     * @return price in dollars
     */
    @Override
    public double calculatePrice() {
        if (weeksSinceLastVisit <= 1) {
            return oneWeekPrice;
        } else if (weeksSinceLastVisit == 2) {
            return twoWeekPrice;
        } else {
            return threeWeekPrice; // 3 weeks (the constructor blocks anything later)
        }
    }

    /**
     * Adds the weeks to the shared extension details.
     *
     * @return details as text
     */
    @Override
    public String getDetails() {
        return super.getDetails() + "\nWeeks since last visit: " + weeksSinceLastVisit;
    }

    /**
     * Converts this fill into save-file fields.
     *
     * @return "FILL|color|weeks|1-week price|2-week price|3-week price|lash map"
     */
    @Override
    public String toFileString() {
        return buildFileString("FILL", weeksSinceLastVisit
                + SEPARATOR + oneWeekPrice
                + SEPARATOR + twoWeekPrice
                + SEPARATOR + threeWeekPrice);
    }
}
