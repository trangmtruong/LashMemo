/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: VisitSelectionListener.java
 * Purpose: Shows a visit's details when it's clicked in the visit history.
 * Date: December 2026
 */
package lashmemo;

import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

/**
 * Shows a visit's details when it's clicked in the visit history.
 *
 * VisitSelectionListener IS a ListSelectionListener (implements the interface).
 *
 * @author Mia Truong
 */
public class VisitSelectionListener implements ListSelectionListener {

    /** The main window. */
    private LashMemoFrame frame;

    /**
     * Creates the listener.
     *
     * @param frame the main window
     */
    public VisitSelectionListener(LashMemoFrame frame) {
        this.frame = frame;
    }

    /**
     * Shows the newly selected visit.
     *
     * @param event the selection change
     */
    @Override
    public void valueChanged(ListSelectionEvent event) {
        if (!event.getValueIsAdjusting()) {
            frame.showVisit(frame.getSelectedVisit());
        }
    }
}
