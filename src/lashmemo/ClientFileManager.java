/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: ClientFileManager.java
 * Purpose: Saves the client book to a text file and loads it back.
 * Date: December 2026
 */
package lashmemo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 * Saves the client book to a text file and loads it back.
 *
 * File format: one CLIENT line per client, followed by one VISIT line
 * for each of that client's visits. Fields are separated by "|".
 *
 * @author Mia Truong
 */
public class ClientFileManager {

    /** Creates a file manager. It keeps no data of its own between saves. */
    public ClientFileManager() {
    }

    /**
     * Saves every client and visit to a text file.
     * Writes a temporary file first, then replaces the real one, so a failed
     * save never erases the last good save. The file is closed automatically
     * by try-with-resources.
     *
     * @param book the client book to save
     * @param path where to save the file
     * @throws IOException if the file can't be written
     */
    public void save(ClientBook book, String path) throws IOException {
        // Write to a temporary file first, so if saving fails partway,
        // the last good save isn't erased.
        Path finalFile = Paths.get(path);
        Path tempFile = Paths.get(path + ".tmp");
        try (BufferedWriter out = new BufferedWriter(new FileWriter(tempFile.toFile()))) {
            for (Client client : book.getClients()) {
                out.write(client.toFileString());
                out.newLine();
                for (Appointment visit : client.getVisits()) {
                    out.write(visit.toFileString());
                    out.newLine();
                }
            }
        }
        // Everything was written, so now replace the real file
        Files.move(tempFile, finalFile, StandardCopyOption.REPLACE_EXISTING);
    }

    /**
     * Loads a client book from a text file.
     * The file is closed automatically by try-with-resources.
     *
     * @param path the file to load
     * @return a client book with every client and visit from the file
     * @throws IOException if the file is missing or a line is damaged
     */
    public ClientBook load(String path) throws IOException {
        ClientBook book = new ClientBook();
        Client currentClient = null;
        int lineNumber = 0;

        try (BufferedReader in = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = in.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) {
                    continue;
                }
                // -1 keeps empty fields, like a client with no notes
                String[] parts = line.split("\\|", -1);
                try {
                    if (parts[0].equals("CLIENT")) {
                        currentClient = new Client(parts[1], parts[2], parts[3], parts[4]);
                        book.addClient(currentClient);
                    } else if (parts[0].equals("VISIT")) {
                        if (currentClient == null) {
                            throw new IOException("Line " + lineNumber + " is a visit with no client above it.");
                        }
                        currentClient.addVisit(readVisit(parts, lineNumber));
                    } else {
                        throw new IOException("Line " + lineNumber + " is not a client or a visit.");
                    }
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e) {
                    // Missing fields, a number that isn't a number (NumberFormatException
                    // is a kind of IllegalArgumentException), or a bad lash layer
                    throw new IOException("Line " + lineNumber + " of the save file is damaged.", e);
                }
            }
        }
        return book;
    }

    /**
     * Builds an appointment from the fields of a VISIT line.
     *
     * @param parts      the fields of the line
     * @param lineNumber line number, for error messages
     * @return the appointment
     * @throws IOException if the service type is unknown
     */
    private Appointment readVisit(String[] parts, int lineNumber) throws IOException {
        String date = parts[1];
        int durationMinutes = Integer.parseInt(parts[2]);
        String visitNotes = parts[3];
        Service service = readService(parts, 4, lineNumber);
        return new Appointment(date, service, durationMinutes, visitNotes);
    }

    /**
     * Builds the right kind of service from its save-file fields.
     *
     * @param parts      the fields of the line
     * @param start      where the service fields start
     * @param lineNumber line number, for error messages
     * @return the service
     * @throws IOException if the service type is unknown
     */
    private Service readService(String[] parts, int start, int lineNumber) throws IOException {
        String type = parts[start];
        switch (type) {
            case "FULLSET":
                return new FullSet(parts[start + 1],
                        readLashMap(parts, start + 3),
                        Double.parseDouble(parts[start + 2]));
            case "FILL":
                // Lash map fields: shape, style, and 3 values for each layer
                int mapFields = 2 + LashMap.LAYER_COUNT * 3;
                int fieldsLeft = parts.length - (start + 1);
                if (fieldsLeft == 4 + mapFields) { // color, weeks, 2 prices, then the map
                    // Older save files had only 2-week and 3-week prices.
                    // Use the 2-week price for 1 week too, like the app used to.
                    double oldTwoWeek = Double.parseDouble(parts[start + 3]);
                    // Old files could have fills past 3 weeks. Those were charged
                    // the 3-week price, so load them as 3 weeks instead of failing.
                    int oldWeeks = Math.min(Integer.parseInt(parts[start + 2]), Fill.MAX_WEEKS);
                    return new Fill(parts[start + 1],
                            readLashMap(parts, start + 5),
                            oldWeeks,
                            oldTwoWeek, oldTwoWeek,
                            Double.parseDouble(parts[start + 4]));
                }
                return new Fill(parts[start + 1],
                        readLashMap(parts, start + 6),
                        Integer.parseInt(parts[start + 2]),
                        Double.parseDouble(parts[start + 3]),
                        Double.parseDouble(parts[start + 4]),
                        Double.parseDouble(parts[start + 5]));
            case "LIFT":
                String tint = parts[start + 1];
                double flatPrice = Double.parseDouble(parts[start + 2]);
                if (parts[start + 3].equals("ADDON")) {
                    return new KoreanLashLift(tint, flatPrice,
                            Double.parseDouble(parts[start + 4]),
                            readLashMap(parts, start + 5));
                }
                return new KoreanLashLift(tint, flatPrice);
            default:
                throw new IOException("Line " + lineNumber + " has an unknown service: " + type);
        }
    }

    /**
     * Builds a lash map from its save-file fields: shape, style, then
     * min, max, and diameter for each of the 3 layers ("-" means empty).
     *
     * @param parts the fields of the line
     * @param start where the lash map fields start
     * @return the lash map
     */
    private LashMap readLashMap(String[] parts, int start) {
        LashMap map = new LashMap(parts[start], parts[start + 1]);
        for (int layer = 0; layer < LashMap.LAYER_COUNT; layer++) {
            int field = start + 2 + layer * 3;
            if (!parts[field].equals("-")) {
                map.setLayer(layer, new LashLayer(
                        Integer.parseInt(parts[field]),
                        Integer.parseInt(parts[field + 1]),
                        Double.parseDouble(parts[field + 2])));
            }
        }
        return map;
    }
}
