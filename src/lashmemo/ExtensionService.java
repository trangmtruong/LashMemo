/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: ExtensionService.java
 * Purpose: Parent class for lash extension services (full sets and fills).
 * Date: December 2026
 */
package lashmemo;

/**
 * Parent class for lash extension services (full sets and fills).
 * Holds what every extension service shares: lash color and a lash map.
 *
 * Inheritance: ExtensionService IS-A Service.
 * Aggregation: ExtensionService HAS-A LashMap.
 *
 * @author Mia Truong
 */
public abstract class ExtensionService extends Service {

    /** Lash color, like "Black" or "Brown". */
    private String color;

    /** The lash map used for this set. ExtensionService HAS-A LashMap. */
    private LashMap lashMap;

    /**
     * Creates an extension service.
     *
     * @param name    display name of the service
     * @param color   lash color
     * @param lashMap lash map used
     */
    public ExtensionService(String name, String color, LashMap lashMap) {
        super(name);
        this.color = color;
        this.lashMap = lashMap;
    }

    /**

     * Returns the lash color.

     *

     * @return the lash color

     */
    public String getColor() {
        return color;
    }

    /**

     * Returns the lash map.

     *

     * @return the lash map

     */
    public LashMap getLashMap() {
        return lashMap;
    }

    /**
     * Describes the color and lash map. Shared by FullSet and Fill.
     *
     * @return details as text
     */
    @Override
    public String getDetails() {
        return super.getDetails() + "\nColor: " + color + "\nLash map: " + lashMap;
    }

    /**
     * Builds the save line shared by every extension service:
     * type, color, the service's own fields, then the lash map.
     * FullSet and Fill only pass in the parts that are different.
     *
     * @param type          the service type, like "FULLSET" or "FILL"
     * @param serviceFields the fields only this kind of service has
     * @return the full save line for this service
     */
    protected String buildFileString(String type, String serviceFields) {
        return type + SEPARATOR + Saveable.clean(color)
                + SEPARATOR + serviceFields
                + SEPARATOR + lashMap.toFileString();
    }
}
