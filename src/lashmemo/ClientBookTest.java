/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: ClientBookTest.java
 * Purpose: Checks that searching the client book finds the right client, and throws ClientNotFoundException when there is no match.
 * Date: December 2026
 */
package lashmemo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Checks that searching the client book finds the right client,
 * and throws ClientNotFoundException when there is no match.
 *
 * @author Mia Truong
 */
public class ClientBookTest {

    /** Client book with two sample clients. */
    private ClientBook book;

    /** Builds a client book with two clients before each test. */
    @BeforeEach
    public void setUp() {
        book = new ClientBook();
        book.addClient(new Client("Jessica Tran", "(619) 555-0142", "", ""));
        book.addClient(new Client("Kayla Nguyen", "(619) 555-0199", "", ""));
    }

    /** Finds a client with the exact name. */
    @Test
    public void findsExactName() throws ClientNotFoundException {
        assertEquals("Jessica Tran", book.findClient("Jessica Tran").getName());
    }

    /** Finds a client no matter the upper/lower case. */
    @Test
    public void ignoresCase() throws ClientNotFoundException {
        assertEquals("Kayla Nguyen", book.findClient("kayla nguyen").getName());
    }

    /** Ignores extra spaces around the name. */
    @Test
    public void ignoresExtraSpaces() throws ClientNotFoundException {
        assertEquals("Jessica Tran", book.findClient("  Jessica Tran ").getName());
    }

    /** Throws ClientNotFoundException when the client isn't in the book. */
    @Test
    public void throwsWhenNotFound() {
        assertThrows(ClientNotFoundException.class, () -> book.findClient("Amanda Lee"));
    }

    /** Throws ClientNotFoundException when the book is empty. */
    @Test
    public void throwsWhenBookIsEmpty() {
        ClientBook emptyBook = new ClientBook();
        assertThrows(ClientNotFoundException.class, () -> emptyBook.findClient("Jessica Tran"));
    }

    /**
     * Part of a first name finds every client with that name.
     *
     * @throws ClientNotFoundException if the search finds nobody
     */
    @Test
    public void partialSearchFindsAllMatches() throws ClientNotFoundException {
        ClientBook jessBook = new ClientBook();
        jessBook.addClient(new Client("Jess Tran", "", "", ""));
        jessBook.addClient(new Client("Jess Thompson", "", "", ""));
        jessBook.addClient(new Client("Jessica White", "", "", ""));
        jessBook.addClient(new Client("Kayla Nguyen", "", "", ""));

        ArrayList<Client> matches = jessBook.searchClients("jess");
        assertEquals(3, matches.size());
        assertEquals("Jess Tran", matches.get(0).getName());
        assertEquals("Jessica White", matches.get(2).getName());
    }

    /**
     * A last name alone also works.
     *
     * @throws ClientNotFoundException if the search finds nobody
     */
    @Test
    public void partialSearchByLastName() throws ClientNotFoundException {
        ArrayList<Client> matches = book.searchClients("NGUYEN");
        assertEquals(1, matches.size());
        assertEquals("Kayla Nguyen", matches.get(0).getName());
    }

    /** A partial search with no matches throws ClientNotFoundException. */
    @Test
    public void partialSearchNoMatchThrows() {
        assertThrows(ClientNotFoundException.class, () -> book.searchClients("Amanda"));
    }

    /** hasClient() answers yes or no without throwing. */
    @Test
    public void hasClientChecksExactName() {
        assertEquals(true, book.hasClient("jessica tran"));
        assertEquals(false, book.hasClient("Jessica"));
    }
}
