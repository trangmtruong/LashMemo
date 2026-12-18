/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: LashMemoFrame.java
 * Purpose: The main LashMemo window (the "view" in MVC).
 * Date: December 2026
 */
package lashmemo;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

/**
 * The main LashMemo window (the "view" in MVC).
 * Left side: client list with search, Add, and Delete.
 * Right side: the selected client's info, visit history, and visit details.
 * Menu bar: File &gt; Open and File &gt; Save.
 *
 * Inheritance: LashMemoFrame IS-A JFrame.
 * Aggregation: LashMemoFrame HAS-A ClientBook and HAS-A ClientFileManager.
 *
 * @author Mia Truong
 */
public class LashMemoFrame extends JFrame {

    /** Version number required by Java for Swing subclasses. */
    private static final long serialVersionUID = 1L;

    /** All clients shown in the app. LashMemoFrame HAS-A ClientBook. */
    private ClientBook clientBook;

    /** Saves and loads the client book. LashMemoFrame HAS-A ClientFileManager. */
    private ClientFileManager fileManager;

    /** Holds the clients shown in the client list. */
    private DefaultListModel<Client> clientListModel;

    /** List of client names. */
    private JList<Client> clientList;

    /** Box where the user types a name to search. */
    private JTextField searchField;

    /** Shows the selected client's info. */
    private JTextArea clientInfoArea;

    /** Holds the visits shown in the visit history list. */
    private DefaultListModel<Appointment> visitListModel;

    /** List of the selected client's visits. */
    private JList<Appointment> visitList;

    /** Shows the selected visit's details. */
    private JTextArea visitDetailsArea;

    /** True when clients or visits changed since the last save or open. */
    private boolean unsavedChanges;

    /** Builds the main window with an empty client book. */
    public LashMemoFrame() {
        super("LashMemo");
        clientBook = new ClientBook();
        fileManager = new ClientFileManager();

        // Don't close right away: CloseWindowListener asks first if there are unsaved changes
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new CloseWindowListener(this));
        setJMenuBar(buildMenuBar());

        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        content.add(buildClientPanel(), BorderLayout.WEST);
        content.add(buildDetailsPanel(), BorderLayout.CENTER);
        setContentPane(content);

        setSize(900, 620);
        setLocationRelativeTo(null);
    }

    /**
     * Builds the File menu with Open and Save.
     *
     * @return the menu bar
     */
    private JMenuBar buildMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        JMenuItem openItem = new JMenuItem("Open...");
        openItem.addActionListener(new OpenMenuListener(this));
        JMenuItem saveItem = new JMenuItem("Save...");
        saveItem.addActionListener(new SaveMenuListener(this));

        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        menuBar.add(fileMenu);
        return menuBar;
    }

    /**
     * Builds the left side: search box, client list, and Add/Delete buttons.
     *
     * @return the client panel
     */
    private JPanel buildClientPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setPreferredSize(new Dimension(270, 0));
        panel.setBorder(BorderFactory.createTitledBorder("Clients"));

        // Search row
        searchField = new JTextField();
        searchField.setToolTipText("Type part of a name. Leave blank and search to show everyone.");
        JButton searchButton = new JButton("Search");
        SearchButtonListener searchListener = new SearchButtonListener(this);
        searchButton.addActionListener(searchListener);
        searchField.addActionListener(searchListener); // pressing Enter also searches
        JPanel searchRow = new JPanel(new BorderLayout(5, 5));
        searchRow.add(searchField, BorderLayout.CENTER);
        searchRow.add(searchButton, BorderLayout.EAST);
        panel.add(searchRow, BorderLayout.NORTH);

        // Client list
        clientListModel = new DefaultListModel<Client>();
        clientList = new JList<Client>(clientListModel);
        clientList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        clientList.addListSelectionListener(new ClientSelectionListener(this));
        panel.add(new JScrollPane(clientList), BorderLayout.CENTER);

        // Add / Delete buttons
        JButton addButton = new JButton("Add Client");
        addButton.addActionListener(new AddClientButtonListener(this));
        JButton deleteButton = new JButton("Delete Client");
        deleteButton.addActionListener(new DeleteClientButtonListener(this));
        JPanel buttonRow = new JPanel(new GridLayout(1, 2, 5, 5));
        buttonRow.add(addButton);
        buttonRow.add(deleteButton);
        panel.add(buttonRow, BorderLayout.SOUTH);

        return panel;
    }

    /**
     * Builds the right side: client info, visit history, visit details,
     * and the New Visit button.
     *
     * @return the details panel
     */
    private JPanel buildDetailsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        clientInfoArea = makeReadOnlyArea(4);
        JScrollPane infoScroll = new JScrollPane(clientInfoArea);
        infoScroll.setBorder(BorderFactory.createTitledBorder("Client"));
        panel.add(infoScroll, BorderLayout.NORTH);

        visitListModel = new DefaultListModel<Appointment>();
        visitList = new JList<Appointment>(visitListModel);
        visitList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        visitList.addListSelectionListener(new VisitSelectionListener(this));
        JScrollPane historyScroll = new JScrollPane(visitList);
        historyScroll.setBorder(BorderFactory.createTitledBorder("Visit history"));

        visitDetailsArea = makeReadOnlyArea(10);
        JScrollPane detailsScroll = new JScrollPane(visitDetailsArea);
        detailsScroll.setBorder(BorderFactory.createTitledBorder("Visit details"));

        JPanel middle = new JPanel(new GridLayout(2, 1, 10, 10));
        middle.add(historyScroll);
        middle.add(detailsScroll);
        panel.add(middle, BorderLayout.CENTER);

        JButton newVisitButton = new JButton("New Visit");
        newVisitButton.addActionListener(new NewVisitButtonListener(this));
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(new JLabel("Select a client, then add today's visit:"));
        bottom.add(newVisitButton);
        panel.add(bottom, BorderLayout.SOUTH);

        return panel;
    }

    /**
     * Makes a text area the user can read but not type in.
     *
     * @param rows how many rows tall
     * @return the text area
     */
    private JTextArea makeReadOnlyArea(int rows) {
        JTextArea area = new JTextArea(rows, 30);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        return area;
    }

    /**
     * Returns the client book.
     *
     * @return the client book
     */
    public ClientBook getClientBook() {
        return clientBook;
    }

    /**
     * Replaces the client book (after loading a file) and refreshes the screen.
     *
     * @param clientBook the new client book
     */
    public void setClientBook(ClientBook clientBook) {
        this.clientBook = clientBook;
        refreshClientList();
        showClient(null);
        markSaved(); // just opened, so nothing is unsaved yet
    }

    /**
     * Returns whether anything changed since the last save or open.
     *
     * @return true if there are unsaved changes
     */
    public boolean hasUnsavedChanges() {
        return unsavedChanges;
    }

    /** Remembers that something changed and isn't saved yet. */
    public void markUnsaved() {
        unsavedChanges = true;
    }

    /** Remembers that everything is saved. */
    public void markSaved() {
        unsavedChanges = false;
    }

    /**
     * Returns the file manager.
     *
     * @return the file manager
     */
    public ClientFileManager getFileManager() {
        return fileManager;
    }

    /**
     * Returns the text typed in the search box.
     *
     * @return the text typed in the search box
     */
    public String getSearchText() {
        return searchField.getText();
    }

    /**
     * Returns the selected client, or null if none.
     *
     * @return the selected client, or null if none
     */
    public Client getSelectedClient() {
        return clientList.getSelectedValue();
    }

    /**
     * Returns the selected visit, or null if none.
     *
     * @return the selected visit, or null if none
     */
    public Appointment getSelectedVisit() {
        return visitList.getSelectedValue();
    }

    /** Reloads the client list with every client in the client book. */
    public void refreshClientList() {
        searchField.setText(""); // showing everyone, so clear the old search
        showClientList(clientBook.getClients());
    }

    /**
     * Shows only the given clients in the client list (like search results).
     *
     * @param clients the clients to show
     */
    public void showClientList(ArrayList<Client> clients) {
        clientListModel.clear();
        for (Client client : clients) {
            clientListModel.addElement(client);
        }
    }

    /**
     * Selects a client in the list, which also shows their info.
     *
     * @param client the client to select
     */
    public void selectClient(Client client) {
        clientList.setSelectedValue(client, true);
    }

    /**
     * Shows a client's info and visit history. Pass null to clear the screen.
     *
     * @param client the client to show, or null
     */
    public void showClient(Client client) {
        visitListModel.clear();
        visitDetailsArea.setText("");
        if (client == null) {
            clientInfoArea.setText("");
            return;
        }
        clientInfoArea.setText("Name: " + client.getName()
                + "\nPhone: " + client.getPhone()
                + "\nClient notes: " + client.getClientNotes()
                + "\nLash goals: " + client.getLashGoals());
        for (Appointment visit : client.getVisits()) {
            visitListModel.addElement(visit);
        }
    }

    /**
     * Shows a visit's details. Pass null to clear them.
     *
     * @param visit the visit to show, or null
     */
    public void showVisit(Appointment visit) {
        if (visit == null) {
            visitDetailsArea.setText("");
        } else {
            visitDetailsArea.setText(visit.getDetails());
            visitDetailsArea.setCaretPosition(0);
        }
    }

    /**
     * Selects a visit in the visit history list, which also shows its details.
     *
     * @param visit the visit to select
     */
    public void selectVisit(Appointment visit) {
        visitList.setSelectedValue(visit, true);
    }
}
