package lashmemo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JOptionPane;

/**
 * Searches for clients when the Search button is clicked
 * (or Enter is pressed in the search box). Typing part of a name, like "Jess",
 * shows every client with that in their name. A blank search shows everyone.
 *
 * SearchButtonListener IS an ActionListener (implements the interface).
 *
 * @author Mia Truong
 */
public class SearchButtonListener implements ActionListener {

    /** The main window. */
    private LashMemoFrame frame;

    /**
     * Creates the listener.
     *
     * @param frame the main window
     */
    public SearchButtonListener(LashMemoFrame frame) {
        this.frame = frame;
    }

    /**
     * Shows every client whose name matches, and selects them if there's
     * only one. If there's no match, catches ClientNotFoundException and
     * shows a pop-up instead of crashing.
     *
     * @param event the click
     */
    @Override
    public void actionPerformed(ActionEvent event) {
        String text = frame.getSearchText();
        if (text.isBlank()) {
            frame.refreshClientList(); // blank search shows all clients again
            frame.showClient(null);
            return;
        }
        try {
            ArrayList<Client> matches = frame.getClientBook().searchClients(text);
            frame.showClientList(matches);
            if (matches.size() == 1) {
                frame.selectClient(matches.get(0));
            } else {
                frame.showClient(null);
            }
        } catch (ClientNotFoundException e) {
            JOptionPane.showMessageDialog(frame, e.getMessage(),
                    "Client Not Found", JOptionPane.WARNING_MESSAGE);
        }
    }
}
