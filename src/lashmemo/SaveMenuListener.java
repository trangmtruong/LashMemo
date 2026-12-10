package lashmemo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

/**
 * Saves the client book to a text file when File &gt; Save is clicked.
 *
 * SaveMenuListener IS an ActionListener (implements the interface).
 *
 * @author Mia Truong
 */
public class SaveMenuListener implements ActionListener {

    /** The main window. */
    private LashMemoFrame frame;

    /**
     * Creates the listener.
     *
     * @param frame the main window
     */
    public SaveMenuListener(LashMemoFrame frame) {
        this.frame = frame;
    }

    /**
     * Asks where to save, then saves. Shows a pop-up if saving fails.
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
        String path = chooser.getSelectedFile().getPath();
        try {
            frame.getFileManager().save(frame.getClientBook(), path);
            JOptionPane.showMessageDialog(frame, "Saved to " + path,
                    "Saved", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Couldn't save the file.\n" + e.getMessage(),
                    "Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
