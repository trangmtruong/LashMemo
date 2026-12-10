package lashmemo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

/**
 * Loads a client book from a text file when File &gt; Open is clicked.
 *
 * OpenMenuListener IS an ActionListener (implements the interface).
 *
 * @author Mia Truong
 */
public class OpenMenuListener implements ActionListener {

    /** The main window. */
    private LashMemoFrame frame;

    /**
     * Creates the listener.
     *
     * @param frame the main window
     */
    public OpenMenuListener(LashMemoFrame frame) {
        this.frame = frame;
    }

    /**
     * Asks which file to open, then loads it. If the file is missing or
     * damaged, shows a pop-up and keeps the current clients.
     *
     * @param event the click
     */
    @Override
    public void actionPerformed(ActionEvent event) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(frame) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        String path = chooser.getSelectedFile().getPath();
        try {
            ClientBook book = frame.getFileManager().load(path);
            frame.setClientBook(book);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Couldn't open the file.\n" + e.getMessage(),
                    "Open Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
