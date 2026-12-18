/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: CloseWindowListener.java
 * Purpose: Asks before closing the app if there are unsaved changes.
 * Date: December 2026
 */
package lashmemo;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JOptionPane;

/**
 * Asks before closing the app if there are unsaved changes,
 * so clients and visits aren't lost by accident.
 *
 * Inheritance: CloseWindowListener IS-A WindowAdapter.
 * Aggregation: CloseWindowListener HAS-A LashMemoFrame.
 *
 * @author Mia Truong
 */
public class CloseWindowListener extends WindowAdapter {

    /** The main window. */
    private final LashMemoFrame frame;

    /**
     * Creates the listener.
     *
     * @param frame the main window
     */
    public CloseWindowListener(LashMemoFrame frame) {
        this.frame = frame;
    }

    /**
     * Closes the app, but asks first if anything isn't saved.
     *
     * @param event the close
     */
    @Override
    public void windowClosing(WindowEvent event) {
        if (frame.hasUnsavedChanges()) {
            int choice = JOptionPane.showConfirmDialog(frame,
                    "You have changes that aren't saved. Close without saving?",
                    "Unsaved Changes", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (choice != JOptionPane.YES_OPTION) {
                return; // stay open so they can use File > Save
            }
        }
        frame.dispose();
        System.exit(0);
    }
}
