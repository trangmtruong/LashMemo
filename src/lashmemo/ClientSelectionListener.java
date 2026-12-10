package lashmemo;

import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

/**
 * Shows a client's info and visit history when they're clicked in the list.
 *
 * ClientSelectionListener IS a ListSelectionListener (implements the interface).
 *
 * @author Mia Truong
 */
public class ClientSelectionListener implements ListSelectionListener {

    /** The main window. */
    private LashMemoFrame frame;

    /**
     * Creates the listener.
     *
     * @param frame the main window
     */
    public ClientSelectionListener(LashMemoFrame frame) {
        this.frame = frame;
    }

    /**
     * Shows the newly selected client.
     *
     * @param event the selection change
     */
    @Override
    public void valueChanged(ListSelectionEvent event) {
        if (!event.getValueIsAdjusting()) {
            frame.showClient(frame.getSelectedClient());
        }
    }
}
