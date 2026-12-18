/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: ClientFileManagerTest.java
 * Purpose: Checks that saving and loading keeps every client and visit, and that missing or damaged files throw IOException instead of crashing.
 * Date: December 2026
 */
package lashmemo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Checks that saving and loading keeps every client and visit,
 * and that missing or damaged files throw IOException instead of crashing.
 *
 * @author Mia Truong
 */
public class ClientFileManagerTest {

    /** The file manager being tested. */
    private ClientFileManager manager;

    /** A temporary file to save to. */
    private File tempFile;

    /**
     * Creates the file manager and a temporary file before each test.
     *
     * @throws IOException if the temporary file can't be created
     */
    @BeforeEach
    public void setUp() throws IOException {
        manager = new ClientFileManager();
        tempFile = File.createTempFile("lashmemo", ".txt");
        tempFile.deleteOnExit();
    }

    /**
     * Builds a client book with one client and one of each service.
     *
     * @return the sample client book
     */
    private ClientBook sampleBook() {
        LashMap map = new LashMap("Cat eye", "Wispy");
        map.setLayer(LashMap.TOP, new LashLayer(11, 15, 0.07));
        map.setLayer(LashMap.MIDDLE, new LashLayer(9, 12, 0.05));
        map.setLayer(LashMap.BOTTOM, new LashLayer(7, 10, 0.15));

        Client client = new Client("Jessica Tran", "(619) 555-0142",
                "Sensitive to glue fumes", "Fuller look by summer");
        client.addVisit(new Appointment("10/28/2026", new Fill("Black", map, 2, 60, 100, 120), 75, "Ask about Cancun"));
        client.addVisit(new Appointment("10/14/2026", new FullSet("Black", map, 150), 120, "Leaving for Cancun"));
        client.addVisit(new Appointment("09/16/2026", new KoreanLashLift("Brown", 85, 35, map), 90, "First lift"));
        client.addVisit(new Appointment("08/01/2026", new KoreanLashLift("None", 85), 60, ""));

        ClientBook book = new ClientBook();
        book.addClient(client);
        return book;
    }

    /**
     * Saving then loading gives back the same client, visits, and prices.
     *
     * @throws Exception if saving or loading fails
     */
    @Test
    public void saveThenLoadKeepsEverything() throws Exception {
        ClientBook original = sampleBook();
        manager.save(original, tempFile.getPath());
        ClientBook loaded = manager.load(tempFile.getPath());

        Client client = loaded.findClient("Jessica Tran");
        assertEquals("Fuller look by summer", client.getLashGoals());
        assertEquals(4, client.getVisits().size());
        assertEquals(100, client.getVisits().get(0).getPrice(), 0.001);
        assertEquals(150, client.getVisits().get(1).getPrice(), 0.001);
        assertEquals(120, client.getVisits().get(2).getPrice(), 0.001);
        assertEquals(85, client.getVisits().get(3).getPrice(), 0.001);

        // Every visit's details (lash map, tint, notes) match the original
        for (int i = 0; i < 4; i++) {
            assertEquals(original.getClients().get(0).getVisits().get(i).getDetails(),
                    client.getVisits().get(i).getDetails());
        }
    }

    /** Loading a file that doesn't exist throws IOException. */
    @Test
    public void missingFileThrows() {
        assertThrows(IOException.class, () -> manager.load("no_such_folder/no_such_file.txt"));
    }

    /**
     * A line with missing fields throws IOException.
     *
     * @throws IOException if the test file can't be written
     */
    @Test
    public void damagedLineThrows() throws IOException {
        try (FileWriter out = new FileWriter(tempFile)) {
            out.write("CLIENT|Only a name\n");
        }
        assertThrows(IOException.class, () -> manager.load(tempFile.getPath()));
    }

    /**
     * A visit with letters where a number should be throws IOException.
     *
     * @throws IOException if the test file can't be written
     */
    @Test
    public void badNumberThrows() throws IOException {
        try (FileWriter out = new FileWriter(tempFile)) {
            out.write("CLIENT|Jessica Tran|555|notes|goals\n");
            out.write("VISIT|10/28/2026|seventy|notes|LIFT|Brown|85.0|NOADDON\n");
        }
        assertThrows(IOException.class, () -> manager.load(tempFile.getPath()));
    }

    /**
     * A "|" typed into notes is saved as "/" so it doesn't break the file.
     *
     * @throws Exception if saving or loading fails
     */
    @Test
    public void separatorInNotesIsCleaned() throws Exception {
        ClientBook book = new ClientBook();
        Client client = new Client("Kayla Nguyen", "555", "likes | wispy", "");
        book.addClient(client);
        manager.save(book, tempFile.getPath());

        Client loaded = manager.load(tempFile.getPath()).findClient("Kayla Nguyen");
        assertEquals("likes / wispy", loaded.getClientNotes());
    }

    /**
     * A lash layer with a min longer than its max is caught as a damaged file.
     *
     * @throws IOException if the test file can't be written
     */
    @Test
    public void badLashLayerThrows() throws IOException {
        try (FileWriter out = new FileWriter(tempFile)) {
            out.write("CLIENT|Jessica Tran|555|notes|goals\n");
            out.write("VISIT|10/28/2026|75|notes|FULLSET|Black|150.0|Cat eye|Wispy|15|11|0.07|-|-|-|-|-|-\n");
        }
        assertThrows(IOException.class, () -> manager.load(tempFile.getPath()));
    }

    /**
     * A fill saved before the 1-week price was added still loads.
     *
     * @throws Exception if loading fails
     */
    @Test
    public void oldFillFormatStillLoads() throws Exception {
        try (FileWriter out = new FileWriter(tempFile)) {
            out.write("CLIENT|Jessica Tran|555|notes|goals\n");
            out.write("VISIT|10/28/2026|75|notes|FILL|Black|2|65.0|80.0|Cat eye|Wispy|11|15|0.07|-|-|-|-|-|-\n");
        }
        Client client = manager.load(tempFile.getPath()).findClient("Jessica Tran");
        assertEquals(65, client.getVisits().get(0).getPrice(), 0.001);
    }

    /**
     * An old save file with a 4-week fill still opens (as a 3-week fill).
     *
     * @throws Exception if loading fails
     */
    @Test
    public void oldFourWeekFillStillLoads() throws Exception {
        try (FileWriter out = new FileWriter(tempFile)) {
            out.write("CLIENT|Jessica Tran|555|notes|goals\n");
            out.write("VISIT|10/28/2026|75|notes|FILL|Black|4|65.0|80.0|Cat eye|Wispy|11|15|0.07|-|-|-|-|-|-\n");
        }
        Client client = manager.load(tempFile.getPath()).findClient("Jessica Tran");
        assertEquals(80, client.getVisits().get(0).getPrice(), 0.001);
    }

    /**
     * Saving over an old file replaces it and leaves no temporary file behind.
     *
     * @throws Exception if saving or loading fails
     */
    @Test
    public void saveReplacesOldFileCleanly() throws Exception {
        manager.save(sampleBook(), tempFile.getPath());
        ClientBook smallBook = new ClientBook();
        smallBook.addClient(new Client("Kayla Nguyen", "555", "", ""));
        manager.save(smallBook, tempFile.getPath());

        ClientBook loaded = manager.load(tempFile.getPath());
        assertEquals(1, loaded.getClients().size());
        assertEquals("Kayla Nguyen", loaded.getClients().get(0).getName());
        assertEquals(false, new File(tempFile.getPath() + ".tmp").exists());
    }
}
