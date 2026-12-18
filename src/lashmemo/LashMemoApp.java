/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: LashMemoApp.java
 * Purpose: Starts the LashMemo app.
 * Date: December 2026
 */
package lashmemo;

import java.awt.Desktop;
import java.awt.desktop.QuitStrategy;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 * Starts the LashMemo app.
 *
 * @author Mia Truong
 */
public class LashMemoApp {

    /** No objects needed: this class only holds main(). */
    private LashMemoApp() {
    }

    /**
     * Opens the main window. Also sets up a safety net so any unexpected
     * error shows a message to the user instead of silently crashing.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Thread.setDefaultUncaughtExceptionHandler((thread, error) ->
                JOptionPane.showMessageDialog(null,
                        "Something went wrong: "
                                + (error.getMessage() != null ? error.getMessage() : error.toString())
                                + "\nPlease save your work and try again.",
                        "Unexpected Error", JOptionPane.ERROR_MESSAGE));

        // On a Mac, make Cmd+Q close the window normally, so the
        // "unsaved changes" question still shows up
        if (Desktop.isDesktopSupported()
                && Desktop.getDesktop().isSupported(Desktop.Action.APP_QUIT_STRATEGY)) {
            Desktop.getDesktop().setQuitStrategy(QuitStrategy.CLOSE_ALL_WINDOWS);
        }

        SwingUtilities.invokeLater(() -> new LashMemoFrame().setVisible(true));
    }
}
