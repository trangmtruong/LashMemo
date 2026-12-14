/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: LashMemoListener.java
 * Purpose: Parent class for every button and menu listener in the main window.
 * Date: December 2026
 */
package lashmemo;

import java.awt.event.ActionListener;

/**
 * Parent class for every button and menu listener in the main window.
 * Holds the main window so each listener doesn't repeat the same
 * field and constructor. Each child class only writes actionPerformed().
 *
 * LashMemoListener IS an ActionListener (implements the interface).
 * Aggregation: LashMemoListener HAS-A LashMemoFrame.
 *
 * @author Mia Truong
 */
public abstract class LashMemoListener implements ActionListener {

    /** The main window this listener reads from and updates. */
    protected final LashMemoFrame frame;

    /**
     * Stores the main window for the child class to use.
     *
     * @param frame the main window
     */
    public LashMemoListener(LashMemoFrame frame) {
        this.frame = frame;
    }
}
