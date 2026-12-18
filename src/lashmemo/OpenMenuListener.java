/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: OpenMenuListener.java
 * Purpose: Loads a client book from a text file when File > Open is clicked.
 * Date: December 2026
 */
package lashmemo;

import java.awt.event.ActionEvent;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

/**
 * Loads a client book from a text file when File &gt; Open is clicked.
 *
 * Inheritance: OpenMenuListener IS-A LashMemoListener (which IS an ActionListener).
 *
 * @author Mia Truong
 */
public class OpenMenuListener extends LashMemoListener {

    /**
     * Creates the listener.
     *
     * @param frame the main window
     */
    public OpenMenuListener(LashMemoFrame frame) {
        super(frame);
    }

    /**
     * Asks which file to open, then loads it. If the file is missing or
     * damaged, shows a pop-up and keeps the current clients.
     *
     * @param event the click
     */
    @Override
    public void actionPerformed(ActionEvent event) {
        if (frame.hasUnsavedChanges()) {
            int choice = JOptionPane.showConfirmDialog(frame,
                    "Opening a file replaces the clients on screen, and your changes "
                            + "aren't saved yet. Open anyway?",
                    "Unsaved Changes", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (choice != JOptionPane.YES_OPTION) {
                return;
            }
        }
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(frame) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        String path = chooser.getSelectedFile().getPath();
        try {
            ClientBook book = frame.getFileManager().load(path);
            frame.setClientBook(book);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Couldn't open the file.\n" + e.getMessage(),
                    "Open Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
