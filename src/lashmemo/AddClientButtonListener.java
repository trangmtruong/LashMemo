/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: AddClientButtonListener.java
 * Purpose: Opens a small form to add a new client when Add Client is clicked.
 * Date: December 2026
 */
package lashmemo;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Opens a small form to add a new client when Add Client is clicked.
 *
 * Inheritance: AddClientButtonListener IS-A LashMemoListener (which IS an ActionListener).
 *
 * @author Mia Truong
 */
public class AddClientButtonListener extends LashMemoListener {

    /**
     * Creates the listener.
     *
     * @param frame the main window
     */
    public AddClientButtonListener(LashMemoFrame frame) {
        super(frame);
    }

    /**
     * Shows the form, checks the name, and adds the client.
     *
     * @param event the click
     */
    @Override
    public void actionPerformed(ActionEvent event) {
        JTextField nameField = new JTextField(20);
        JTextField phoneField = new JTextField(20);
        JTextField notesField = new JTextField(20);
        JTextField goalsField = new JTextField(20);

        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Phone:"));
        form.add(phoneField);
        form.add(new JLabel("Client notes:"));
        form.add(notesField);
        form.add(new JLabel("Lash goals:"));
        form.add(goalsField);

        int choice = JOptionPane.showConfirmDialog(frame, form, "Add Client",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (choice != JOptionPane.OK_OPTION) {
            return;
        }

        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "A client needs a name.",
                    "Missing Name", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Don't allow two clients with the same name, or search would be confusing
        if (frame.getClientBook().hasClient(name)) {
            JOptionPane.showMessageDialog(frame, name + " is already in your client list.",
                    "Duplicate Client", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Client client = new Client(name, phoneField.getText().trim(),
                notesField.getText().trim(), goalsField.getText().trim());
        frame.getClientBook().addClient(client);
        frame.markUnsaved();
        frame.refreshClientList();
        frame.selectClient(client);
    }
}
