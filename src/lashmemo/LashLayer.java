/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: LashLayer.java
 * Purpose: One layer of a lash map (top, middle, or bottom).
 * Date: December 2026
 */
package lashmemo;

/**
 * One layer of a lash map (top, middle, or bottom).
 * Stores the length range and diameter used for that layer.
 *
 * @author Mia Truong
 */
public class LashLayer {

    /** Shortest lash length in this layer, in mm. */
    private int minLengthMm;

    /** Longest lash length in this layer, in mm. */
    private int maxLengthMm;

    /** Lash diameter (thickness) for this layer, in mm. */
    private double diameterMm;

    /**
     * Creates a lash layer.
     *
     * @param minLengthMm shortest length in mm
     * @param maxLengthMm longest length in mm
     * @param diameterMm  lash diameter in mm
     * @throws IllegalArgumentException if a value is 0 or less,
     *                                  or the min length is longer than the max
     */
    public LashLayer(int minLengthMm, int maxLengthMm, double diameterMm) {
        if (minLengthMm <= 0 || maxLengthMm <= 0 || diameterMm <= 0) {
            throw new IllegalArgumentException("Lengths and diameter must be more than 0.");
        }
        if (minLengthMm > maxLengthMm) {
            throw new IllegalArgumentException("Min length can't be longer than max length.");
        }
        this.minLengthMm = minLengthMm;
        this.maxLengthMm = maxLengthMm;
        this.diameterMm = diameterMm;
    }

    /**

     * Returns shortest length in mm.

     *

     * @return shortest length in mm

     */
    public int getMinLength() {
        return minLengthMm;
    }

    /**

     * Returns longest length in mm.

     *

     * @return longest length in mm

     */
    public int getMaxLength() {
        return maxLengthMm;
    }

    /**

     * Returns diameter in mm.

     *

     * @return diameter in mm

     */
    public double getDiameter() {
        return diameterMm;
    }

    /**
     * Describes this layer, for example "11 to 15 mm, 0.07".
     *
     * @return a short description of the layer
     */
    @Override
    public String toString() {
        return minLengthMm + " to " + maxLengthMm + " mm, " + diameterMm;
    }
}
