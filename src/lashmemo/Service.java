/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: Service.java
 * Purpose: A lash service done at an appointment.
 * Date: December 2026
 */
package lashmemo;

/**
 * A lash service done at an appointment. Abstract because every service
 * is a specific kind (lash lift, full set, or fill).
 *
 * Implements: Saveable (each kind of service writes its own save line).
 *
 * @author Mia Truong
 */
public abstract class Service implements Saveable {

    /** Display name of the service, like "Full Set". */
    private String name;

    /**
     * Creates a service with a name.
     *
     * @param name display name of the service
     */
    public Service(String name) {
        this.name = name;
    }

    /**

     * Returns the service name.

     *

     * @return the service name

     */
    public String getName() {
        return name;
    }

    /**
     * Calculates the price of this service. Each kind of service
     * calculates its price its own way.
     *
     * @return price in dollars
     */
    public abstract double calculatePrice();

    /**
     * Describes the details of this service for the visit screen.
     * This version gives the line every service shares (its name).
     * Each kind of service overrides it, calls super.getDetails(), and adds
     * its own lines, so the GUI never has to check which kind it is.
     *
     * @return details as text
     */
    public String getDetails() {
        return "Service: " + name;
    }
}
