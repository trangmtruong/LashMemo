/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: DeleteClientButtonListener.java
 * Purpose: Deletes the selected client after asking to confirm.
 * Date: December 2026
 */
package lashmemo;

import java.awt.event.ActionEvent;

import javax.swing.JOptionPane;

/**
 * Deletes the selected client after asking to confirm.
 *
 * Inheritance: DeleteClientButtonListener IS-A LashMemoListener (which IS an ActionListener).
 *
 * @author Mia Truong
 */
public class DeleteClientButtonListener extends LashMemoListener {

    /**
     * Creates the listener.
     *
     * @param frame the main window
     */
    public DeleteClientButtonListener(LashMemoFrame frame) {
        super(frame);
    }

    /**
     * Confirms, then removes the selected client.
     *
     * @param event the click
     */
    @Override
    public void actionPerformed(ActionEvent event) {
        Client client = frame.getSelectedClient();
        if (client == null) {
            JOptionPane.showMessageDialog(frame, "Select a client to delete first.",
                    "No Client Selected", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int choice = JOptionPane.showConfirmDialog(frame,
                "Delete " + client.getName() + " and all their visits?",
                "Delete Client", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            frame.getClientBook().removeClient(client);
            frame.markUnsaved();
            frame.refreshClientList();
            frame.showClient(null);
        }
    }
}
