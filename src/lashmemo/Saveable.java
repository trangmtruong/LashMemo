/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: Saveable.java
 * Purpose: Something that can turn itself into a line of text for the save file.
 * Date: December 2026
 */
package lashmemo;

/**
 * Something that can turn itself into a line of text for the save file.
 *
 * @author Mia Truong
 */
public interface Saveable {

    /** Character placed between fields on a line of the save file. */
    String SEPARATOR = "|";

    /**
     * Converts this object into one line of text for the save file.
     *
     * @return a line of text representing this object
     */
    String toFileString();

    /**
     * Makes text safe to save on one line: replaces the separator and line
     * breaks, and turns null into an empty string.
     *
     * @param text the text to clean
     * @return text that is safe to put in the save file
     */
    static String clean(String text) {
        if (text == null) {
            return "";
        }
        return text.replace("|", "/").replace("\n", " ").replace("\r", " ");
    }
}
