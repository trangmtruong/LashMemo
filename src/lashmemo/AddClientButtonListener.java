package lashmemo;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Opens a small form to add a new client when Add Client is clicked.
 *
 * AddClientButtonListener IS an ActionListener (implements the interface).
 *
 * @author Mia Truong
 */
public class AddClientButtonListener implements ActionListener {

    /** The main window. */
    private LashMemoFrame frame;

    /**
     * Creates the listener.
     *
     * @param frame the main window
     */
    public AddClientButtonListener(LashMemoFrame frame) {
        this.frame = frame;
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
        try {
            frame.getClientBook().findClient(name);
            JOptionPane.showMessageDialog(frame, name + " is already in your client list.",
                    "Duplicate Client", JOptionPane.WARNING_MESSAGE);
            return;
        } catch (ClientNotFoundException e) {
            // Not found, so it's safe to add
        }

        Client client = new Client(name, phoneField.getText().trim(),
                notesField.getText().trim(), goalsField.getText().trim());
        frame.getClientBook().addClient(client);
        frame.refreshClientList();
        frame.selectClient(client);
    }
}
