package lashmemo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

/**
 * Opens the New Visit form for the selected client.
 *
 * NewVisitButtonListener IS an ActionListener (implements the interface).
 *
 * @author Mia Truong
 */
public class NewVisitButtonListener implements ActionListener {

    /** The main window. */
    private LashMemoFrame frame;

    /**
     * Creates the listener.
     *
     * @param frame the main window
     */
    public NewVisitButtonListener(LashMemoFrame frame) {
        this.frame = frame;
    }

    /**
     * Opens the form and adds the new visit to the client's history.
     *
     * @param event the click
     */
    @Override
    public void actionPerformed(ActionEvent event) {
        Client client = frame.getSelectedClient();
        if (client == null) {
            JOptionPane.showMessageDialog(frame, "Select a client first.",
                    "No Client Selected", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        VisitFormDialog form = new VisitFormDialog(frame, client.getName());
        form.setVisible(true); // waits here until the form closes

        Appointment visit = form.getAppointment();
        if (visit != null) {
            client.addVisit(visit);
            frame.showClient(client);
            frame.selectVisit(visit);
        }
    }
}
