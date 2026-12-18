/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: SaveMenuListener.java
 * Purpose: Saves the client book to a text file when File > Save is clicked.
 * Date: December 2026
 */
package lashmemo;

import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

/**
 * Saves the client book to a text file when File &gt; Save is clicked.
 *
 * Inheritance: SaveMenuListener IS-A LashMemoListener (which IS an ActionListener).
 *
 * @author Mia Truong
 */
public class SaveMenuListener extends LashMemoListener {

    /**
     * Creates the listener.
     *
     * @param frame the main window
     */
    public SaveMenuListener(LashMemoFrame frame) {
        super(frame);
    }

    /**
     * Asks where to save (and before replacing a file), then saves.
     * Shows a pop-up if saving fails.
     *
     * @param event the click
     */
    @Override
    public void actionPerformed(ActionEvent event) {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("lashmemo_clients.txt"));
        if (chooser.showSaveDialog(frame) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File file = chooser.getSelectedFile();
        if (file.exists()) {
            int choice = JOptionPane.showConfirmDialog(frame,
                    file.getName() + " already exists. Replace it?",
                    "Replace File", JOptionPane.YES_NO_OPTION);
            if (choice != JOptionPane.YES_OPTION) {
                return;
            }
        }
        String path = file.getPath();
        try {
            frame.getFileManager().save(frame.getClientBook(), path);
            frame.markSaved();
            JOptionPane.showMessageDialog(frame, "Saved to " + path,
                    "Saved", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Couldn't save the file.\n" + e.getMessage(),
                    "Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
