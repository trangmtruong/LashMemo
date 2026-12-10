package lashmemo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

/**
 * Searches for a client when the Search button is clicked
 * (or Enter is pressed in the search box).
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
     * Finds the client by name and selects them. If there's no match,
     * catches ClientNotFoundException and shows a pop-up instead of crashing.
     *
     * @param event the click
     */
    @Override
    public void actionPerformed(ActionEvent event) {
        String name = frame.getSearchText();
        if (name.isBlank()) {
            JOptionPane.showMessageDialog(frame, "Type a client's name to search.",
                    "Search", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        try {
            Client client = frame.getClientBook().findClient(name);
            frame.selectClient(client);
        } catch (ClientNotFoundException e) {
            JOptionPane.showMessageDialog(frame, e.getMessage(),
                    "Client Not Found", JOptionPane.WARNING_MESSAGE);
        }
    }
}
