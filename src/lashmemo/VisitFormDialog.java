/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: VisitFormDialog.java
 * Purpose: Pop-up form for entering a new visit.
 * Date: December 2026
 */
package lashmemo;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Pop-up form for entering a new visit. Shows different boxes depending on
 * the service: extensions get color and a lash map, fills also get weeks,
 * and a lash lift gets a tint plus the lash map only if light extensions
 * are added.
 *
 * Inheritance: VisitFormDialog IS-A JDialog.
 *
 * @author Mia Truong
 */
public class VisitFormDialog extends JDialog {

    /** Version number required by Java for Swing subclasses. */
    private static final long serialVersionUID = 1L;

    /** Service choices shown in the drop-down. */
    private static final String[] SERVICES = {"Full Set", "Fill", "Korean Lash Lift"};

    /**
     * Strict date format: "uuuu" is the year, and STRICT rejects
     * dates that don't exist, like 02/30/2026.
     */
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("MM/dd/uuuu").withResolverStyle(ResolverStyle.STRICT);

    /** Column positions in layerFields. */
    /** Column for the min length box. */
    private static final int MIN = 0;

    /** Column for the max length box. */
    private static final int MAX = 1;

    /** Column for the diameter box. */
    private static final int DIAMETER = 2;

    /** One listener shared by the service drop-down and the add-on checkbox. */
    private final ActionListener updateSectionsListener = new UpdateSectionsListener();

    /** The visit built from the form, or null if cancelled. */
    private Appointment appointment;

    /** Drop-down to pick the service. */
    private JComboBox<String> serviceBox;

    /** Visit date in MM/DD/YYYY. */
    private JTextField dateField;

    /** Visit length in minutes. */
    private JTextField durationField;

    /** Notes from the visit. */
    private JTextArea notesArea;

    /** Section only shown for fills. */
    private JPanel fillPanel;

    /** Weeks since the client's last visit. */
    private JTextField weeksField;

    /** Section only shown for extensions. */
    private JPanel colorPanel;

    /** Lash color. */
    private JTextField colorField;

    /** Section only shown for lash lifts. */
    private JPanel liftPanel;

    /** Tint color, or None. */
    private JTextField tintField;

    /** Checked when light extensions are added to a lift. */
    private JCheckBox addOnBox;

    /** Section for the lash map. */
    private JPanel lashMapPanel;

    /** Lash shape, like Cat eye. */
    private JTextField shapeField;

    /** Lash style, like Wispy. */
    private JTextField styleField;

    /**
     * Lash map boxes as a 2D array: one row per layer (top, middle, bottom),
     * one column per value (min length, max length, diameter).
     */
    private JTextField[][] layerFields;

    /**
     * Builds the form.
     *
     * @param owner      the main window
     * @param clientName the client this visit is for
     */
    public VisitFormDialog(LashMemoFrame owner, String clientName) {
        super(owner, "New Visit for " + clientName, true); // true = waits until closed

        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        form.add(buildBasicsPanel());
        form.add(buildFillPanel());
        form.add(buildColorPanel());
        form.add(buildLiftPanel());
        form.add(buildLashMapPanel());
        form.add(buildNotesPanel());

        JButton saveButton = new JButton("Save Visit");
        saveButton.addActionListener(new SaveVisitListener());
        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(new CancelListener());
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(cancelButton);
        buttons.add(saveButton);

        setLayout(new BorderLayout());
        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        updateVisibleSections();
        setLocationRelativeTo(owner);
    }

    /**

     * Returns the new visit, or null if the form was cancelled.

     *

     * @return the new visit, or null if the form was cancelled

     */
    public Appointment getAppointment() {
        return appointment;
    }

    /**

     * Returns service, date, and duration boxes.

     *

     * @return service, date, and duration boxes

     */
    private JPanel buildBasicsPanel() {
        serviceBox = new JComboBox<String>(SERVICES);
        serviceBox.addActionListener(updateSectionsListener);
        dateField = new JTextField(LocalDate.now().format(DATE_FORMAT));
        durationField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Visit"));
        panel.add(new JLabel("Service:"));
        panel.add(serviceBox);
        panel.add(new JLabel("Date (MM/DD/YYYY):"));
        panel.add(dateField);
        panel.add(new JLabel("Duration (minutes):"));
        panel.add(durationField);
        return panel;
    }

    /**

     * Returns weeks since last visit (fills only).

     *

     * @return weeks since last visit (fills only)

     */
    private JPanel buildFillPanel() {
        weeksField = new JTextField();
        fillPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        fillPanel.setBorder(BorderFactory.createTitledBorder("Fill"));
        fillPanel.add(new JLabel("Weeks since last visit:"));
        fillPanel.add(weeksField);
        return fillPanel;
    }

    /**

     * Returns lash color (full sets and fills).

     *

     * @return lash color (full sets and fills)

     */
    private JPanel buildColorPanel() {
        colorField = new JTextField("Black");
        colorPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        colorPanel.setBorder(BorderFactory.createTitledBorder("Extensions"));
        colorPanel.add(new JLabel("Lash color:"));
        colorPanel.add(colorField);
        return colorPanel;
    }

    /**

     * Returns tint and the light extensions checkbox (lash lifts only).

     *

     * @return tint and the light extensions checkbox (lash lifts only)

     */
    private JPanel buildLiftPanel() {
        tintField = new JTextField("None");
        addOnBox = new JCheckBox("Add light extensions (+$"
                + String.format("%.0f", PriceMenu.LIGHT_EXTENSIONS_ADD_ON) + ")");
        addOnBox.addActionListener(updateSectionsListener);

        liftPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        liftPanel.setBorder(BorderFactory.createTitledBorder("Korean Lash Lift"));
        liftPanel.add(new JLabel("Tint (color or None):"));
        liftPanel.add(tintField);
        liftPanel.add(addOnBox);
        liftPanel.add(new JLabel(""));
        return liftPanel;
    }

    /**

     * Returns shape, style, and the 3 x 3 grid of layer boxes.

     *

     * @return shape, style, and the 3 x 3 grid of layer boxes

     */
    private JPanel buildLashMapPanel() {
        shapeField = new JTextField();
        styleField = new JTextField();
        JPanel shapeStyle = new JPanel(new GridLayout(2, 2, 5, 5));
        shapeStyle.add(new JLabel("Shape (like Cat eye):"));
        shapeStyle.add(shapeField);
        shapeStyle.add(new JLabel("Style (like Wispy):"));
        shapeStyle.add(styleField);

        layerFields = new JTextField[LashMap.LAYER_COUNT][3];
        JPanel grid = new JPanel(new GridLayout(4, 4, 5, 5));
        grid.add(new JLabel("Layer"));
        grid.add(new JLabel("Min mm"));
        grid.add(new JLabel("Max mm"));
        grid.add(new JLabel("Diameter"));
        for (int row = 0; row < layerFields.length; row++) {
            grid.add(new JLabel(LashMap.getLayerName(row)));
            for (int col = 0; col < layerFields[row].length; col++) {
                layerFields[row][col] = new JTextField(4);
                grid.add(layerFields[row][col]);
            }
        }

        lashMapPanel = new JPanel(new BorderLayout(5, 5));
        lashMapPanel.setBorder(BorderFactory.createTitledBorder(
                "Lash map (leave a layer blank to skip it)"));
        lashMapPanel.add(shapeStyle, BorderLayout.NORTH);
        lashMapPanel.add(grid, BorderLayout.CENTER);
        return lashMapPanel;
    }

    /**

     * Returns the visit notes box.

     *

     * @return the visit notes box

     */
    private JPanel buildNotesPanel() {
        notesArea = new JTextArea(3, 30);
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Visit notes"));
        panel.add(new JScrollPane(notesArea), BorderLayout.CENTER);
        return panel;
    }

    /** Shows only the boxes that fit the chosen service. */
    private void updateVisibleSections() {
        String service = (String) serviceBox.getSelectedItem();
        boolean isFill = service.equals("Fill");
        boolean isLift = service.equals("Korean Lash Lift");
        boolean isExtension = !isLift;

        fillPanel.setVisible(isFill);
        colorPanel.setVisible(isExtension);
        liftPanel.setVisible(isLift);
        lashMapPanel.setVisible(isExtension || addOnBox.isSelected());
        pack();
    }

    /**
     * Builds the visit from the form.
     *
     * @return the new appointment
     * @throws NumberFormatException    if a number box has letters in it
     * @throws IllegalArgumentException if a value doesn't make sense
     */
    private Appointment buildAppointment() {
        String date = readDate();
        int duration = readInt(durationField, "Duration");
        if (duration <= 0) {
            throw new IllegalArgumentException("Duration must be more than 0 minutes.");
        }

        Service service;
        String choice = (String) serviceBox.getSelectedItem();
        switch (choice) {
            case "Full Set":
                service = new FullSet(colorField.getText().trim(), buildLashMap(), PriceMenu.FULL_SET);
                break;
            case "Fill":
                int weeks = readInt(weeksField, "Weeks since last visit");
                if (weeks < 0) {
                    throw new IllegalArgumentException("Weeks can't be negative.");
                }
                service = new Fill(colorField.getText().trim(), buildLashMap(), weeks,
                        PriceMenu.FILL_TWO_WEEK, PriceMenu.FILL_THREE_WEEK);
                break;
            default: // Korean Lash Lift
                String tint = tintField.getText().trim().isEmpty() ? "None" : tintField.getText().trim();
                if (addOnBox.isSelected()) {
                    service = new KoreanLashLift(tint, PriceMenu.LASH_LIFT,
                            PriceMenu.LIGHT_EXTENSIONS_ADD_ON, buildLashMap());
                } else {
                    service = new KoreanLashLift(tint, PriceMenu.LASH_LIFT);
                }
        }
        return new Appointment(date, service, duration, notesArea.getText().trim());
    }

    /**
     * Builds the lash map from the shape, style, and layer boxes.
     * A layer with all 3 boxes blank is skipped.
     *
     * @return the lash map
     * @throws NumberFormatException    if a layer box has letters in it
     * @throws IllegalArgumentException if a layer is half filled in, or LashLayer rejects its values
     */
    private LashMap buildLashMap() {
        LashMap map = new LashMap(shapeField.getText().trim(), styleField.getText().trim());
        for (int row = 0; row < layerFields.length; row++) {
            String min = layerFields[row][MIN].getText().trim();
            String max = layerFields[row][MAX].getText().trim();
            String diameter = layerFields[row][DIAMETER].getText().trim();

            if (min.isEmpty() && max.isEmpty() && diameter.isEmpty()) {
                continue; // layer skipped
            }
            String layerName = LashMap.getLayerName(row);
            if (min.isEmpty() || max.isEmpty() || diameter.isEmpty()) {
                throw new IllegalArgumentException("Fill in all 3 boxes for the "
                        + layerName + " layer, or leave all 3 blank.");
            }
            int minLength = Integer.parseInt(min);
            int maxLength = Integer.parseInt(max);
            double diameterMm = Double.parseDouble(diameter);
            try {
                // LashLayer checks its own values
                map.setLayer(row, new LashLayer(minLength, maxLength, diameterMm));
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(layerName + " layer: " + e.getMessage());
            }
        }
        return map;
    }

    /**
     * Reads the date box and checks it's a real date in MM/DD/YYYY format.
     * Catches typos like "02/30/2026", "13/01/2026", or random text.
     *
     * @return the date, formatted as MM/DD/YYYY
     * @throws IllegalArgumentException if the date is empty, not real, or in the future
     */
    private String readDate() {
        String text = dateField.getText().trim();
        if (text.isEmpty()) {
            throw new IllegalArgumentException("Please enter the date.");
        }
        LocalDate date;
        try {
            date = LocalDate.parse(text, DATE_FORMAT);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("\"" + text + "\" isn't a real date. "
                    + "Use MM/DD/YYYY, like " + LocalDate.now().format(DATE_FORMAT) + ".");
        }
        if (date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("The visit date can't be in the future.");
        }
        return date.format(DATE_FORMAT);
    }

    /**
     * Reads a whole number from a box, with a clear message if it isn't one.
     *
     * @param field the box to read
     * @param label the box's name, for the error message
     * @return the number
     * @throws IllegalArgumentException if the box is empty or not a whole number
     */
    private int readInt(JTextField field, String label) {
        try {
            return Integer.parseInt(field.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(label + " must be a whole number.");
        }
    }

    /**
     * Shows only the boxes that fit the form. Shared by the service drop-down
     * (when a different service is chosen) and the add-on checkbox (when it's
     * checked or unchecked), since both just need the form to update.
     */
    private class UpdateSectionsListener implements ActionListener {
        /**
         * Updates which sections of the form are shown.
         *
         * @param event the change to the drop-down or checkbox
         */
        @Override
        public void actionPerformed(ActionEvent event) {
            updateVisibleSections();
        }
    }

    /**
     * Builds the visit and closes the form. If something is typed wrong,
     * shows a pop-up and keeps the form open instead of crashing.
     */
    private class SaveVisitListener implements ActionListener {
        /**
         * Tries to save the visit.
         *
         * @param event the click
         */
        @Override
        public void actionPerformed(ActionEvent event) {
            try {
                appointment = buildAppointment();
                dispose();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(VisitFormDialog.this,
                        "Lash lengths must be whole numbers and diameter must be a number, like 0.07.",
                        "Check Your Numbers", JOptionPane.WARNING_MESSAGE);
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(VisitFormDialog.this, e.getMessage(),
                        "Check the Form", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    /** Closes the form without saving. */
    private class CancelListener implements ActionListener {
        /**
         * Closes the form with no visit.
         *
         * @param event the click
         */
        @Override
        public void actionPerformed(ActionEvent event) {
            appointment = null;
            dispose();
        }
    }
}
