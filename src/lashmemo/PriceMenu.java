/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: PriceMenu.java
 * Purpose: The studio's price menu, used when a new visit is entered in the app.
 * Date: December 2026
 */
package lashmemo;

/**
 * The studio's price menu, used when a new visit is entered in the app.
 *
 * @author Mia Truong
 */
public final class PriceMenu {

    /** Price of a full set. */
    public static final double FULL_SET = 150;

    /** Price of a fill at 2 weeks or less. */
    public static final double FILL_TWO_WEEK = 65;

    /** Price of a fill at 3 weeks or more. */
    public static final double FILL_THREE_WEEK = 80;

    /** Price of a Korean lash lift. */
    public static final double LASH_LIFT = 85;

    /** Extra price for adding light extensions to a lash lift. */
    public static final double LIGHT_EXTENSIONS_ADD_ON = 35;

    /** No objects needed: the prices are constants. */
    private PriceMenu() {
    }
}
