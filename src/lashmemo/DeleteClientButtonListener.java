package lashmemo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

/**
 * Deletes the selected client after asking to confirm.
 *
 * DeleteClientButtonListener IS an ActionListener (implements the interface).
 *
 * @author Mia Truong
 */
public class DeleteClientButtonListener implements ActionListener {

    /** The main window. */
    private LashMemoFrame frame;

    /**
     * Creates the listener.
     *
     * @param frame the main window
     */
    public DeleteClientButtonListener(LashMemoFrame frame) {
        this.frame = frame;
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
            frame.refreshClientList();
            frame.showClient(null);
        }
    }
}
