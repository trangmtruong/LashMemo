/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: Client.java
 * Purpose: A lash client: contact info, client notes, lash goals, and visit history.
 * Date: December 2026
 */
package lashmemo;

import java.util.ArrayList;

/**
 * A lash client: contact info, client notes, lash goals, and visit history.
 *
 * Aggregation: Client HAS-MANY Appointments.
 * Implements: Saveable.
 *
 * @author Mia Truong
 */
public class Client implements Saveable {

    /** Client's full name. */
    private String name;

    /** Client's phone number. */
    private String phone;

    /** Notes that stay the same each visit, like glue sensitivity. */
    private String clientNotes;

    /** The look the client wants to work toward. */
    private String lashGoals;

    /** Visit history. Client HAS-MANY Appointments. */
    private ArrayList<Appointment> visits;

    /**
     * Creates a client with no visits yet.
     *
     * @param name        full name
     * @param phone       phone number
     * @param clientNotes notes that stay the same each visit
     * @param lashGoals   lash goals
     */
    public Client(String name, String phone, String clientNotes, String lashGoals) {
        this.name = name;
        this.phone = phone;
        this.clientNotes = clientNotes;
        this.lashGoals = lashGoals;
        this.visits = new ArrayList<Appointment>();
    }

    /**
     * Adds a visit to this client's history.
     *
     * @param appointment the visit to add
     */
    public void addVisit(Appointment appointment) {
        visits.add(appointment);
    }

    /**

     * Returns the client's name.

     *

     * @return the client's name

     */
    public String getName() {
        return name;
    }

    /**

     * Returns the client's phone number.

     *

     * @return the client's phone number

     */
    public String getPhone() {
        return phone;
    }

    /**

     * Returns the client notes.

     *

     * @return the client notes

     */
    public String getClientNotes() {
        return clientNotes;
    }

    /**

     * Returns the lash goals.

     *

     * @return the lash goals

     */
    public String getLashGoals() {
        return lashGoals;
    }

    /**

     * Returns the visit history.

     *

     * @return the visit history

     */
    public ArrayList<Appointment> getVisits() {
        return visits;
    }

    /**

     * Returns the client's name, so lists show names.

     *

     * @return the client's name, so lists show names

     */
    @Override
    public String toString() {
        return name;
    }

    /**
     * Converts this client into a line for the save file.
     *
     * @return "CLIENT|name|phone|client notes|lash goals"
     */
    @Override
    public String toFileString() {
        return "CLIENT" + SEPARATOR + Saveable.clean(name)
                + SEPARATOR + Saveable.clean(phone)
                + SEPARATOR + Saveable.clean(clientNotes)
                + SEPARATOR + Saveable.clean(lashGoals);
    }
}
