/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: LashLayerTest.java
 * Purpose: Checks that a LashLayer only accepts values that make sense.
 * Date: December 2026
 */
package lashmemo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Checks that a LashLayer only accepts values that make sense.
 *
 * @author Mia Truong
 */
public class LashLayerTest {

    /** A normal layer keeps its values. */
    @Test
    public void validLayerKeepsValues() {
        LashLayer layer = new LashLayer(11, 15, 0.07);
        assertEquals(11, layer.getMinLength());
        assertEquals(15, layer.getMaxLength());
        assertEquals(0.07, layer.getDiameter(), 0.0001);
    }

    /** One length for the whole layer (min equals max) is allowed. */
    @Test
    public void sameMinAndMaxIsAllowed() {
        LashLayer layer = new LashLayer(12, 12, 0.05);
        assertEquals(12, layer.getMaxLength());
    }

    /** A min length longer than the max is rejected. */
    @Test
    public void minLongerThanMaxThrows() {
        assertThrows(IllegalArgumentException.class, () -> new LashLayer(15, 11, 0.07));
    }

    /** A diameter of 0 is rejected. */
    @Test
    public void zeroDiameterThrows() {
        assertThrows(IllegalArgumentException.class, () -> new LashLayer(11, 15, 0));
    }

    /** A negative length is rejected. */
    @Test
    public void negativeLengthThrows() {
        assertThrows(IllegalArgumentException.class, () -> new LashLayer(-1, 15, 0.07));
    }
}
