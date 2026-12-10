package lashmemo;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 * Starts the LashMemo app.
 *
 * @author Mia Truong
 */
public class LashMemoApp {

    /**
     * Opens the main window. Also sets up a safety net so any unexpected
     * error shows a message to the user instead of silently crashing.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Thread.setDefaultUncaughtExceptionHandler((thread, error) ->
                JOptionPane.showMessageDialog(null,
                        "Something went wrong: " + error.getMessage()
                                + "\nPlease save your work and try again.",
                        "Unexpected Error", JOptionPane.ERROR_MESSAGE));

        SwingUtilities.invokeLater(() -> new LashMemoFrame().setVisible(true));
    }
}
