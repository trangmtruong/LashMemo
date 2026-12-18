/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: NewVisitButtonListener.java
 * Purpose: Opens the New Visit form for the selected client.
 * Date: December 2026
 */
package lashmemo;

import java.awt.event.ActionEvent;

import javax.swing.JOptionPane;

/**
 * Opens the New Visit form for the selected client.
 *
 * Inheritance: NewVisitButtonListener IS-A LashMemoListener (which IS an ActionListener).
 *
 * @author Mia Truong
 */
public class NewVisitButtonListener extends LashMemoListener {

    /**
     * Creates the listener.
     *
     * @param frame the main window
     */
    public NewVisitButtonListener(LashMemoFrame frame) {
        super(frame);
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
            frame.markUnsaved();
            frame.showClient(client);
            frame.selectVisit(visit);
        }
    }
}
