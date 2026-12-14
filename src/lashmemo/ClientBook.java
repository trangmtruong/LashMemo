/*
 * Name: Mia Truong
 * Course: CISC 191 - Intermediate Java Programming
 * Project: LashMemo (client records app for lash artists)
 * File: ClientBook.java
 * Purpose: The lash artist's list of all clients.
 * Date: December 2026
 */
package lashmemo;

import java.util.ArrayList;

/**
 * The lash artist's list of all clients.
 *
 * Aggregation: ClientBook HAS-MANY Clients.
 *
 * @author Mia Truong
 */
public class ClientBook {

    /** All clients. ClientBook HAS-MANY Clients. */
    private ArrayList<Client> clients;

    /** Creates an empty client book. */
    public ClientBook() {
        clients = new ArrayList<Client>();
    }

    /**
     * Adds a client to the book.
     *
     * @param client the client to add
     */
    public void addClient(Client client) {
        clients.add(client);
    }

    /**
     * Removes a client from the book.
     *
     * @param client the client to remove
     */
    public void removeClient(Client client) {
        clients.remove(client);
    }

    /**

     * Returns all clients.

     *

     * @return all clients

     */
    public ArrayList<Client> getClients() {
        return clients;
    }

    /**
     * Finds a client by name (ignoring upper/lower case).
     *
     * @param name the name to search for
     * @return the matching client
     * @throws ClientNotFoundException if no client has that name
     */
    public Client findClient(String name) throws ClientNotFoundException {
        Client client = lookUp(name);
        if (client == null) {
            throw new ClientNotFoundException(name);
        }
        return client;
    }

    /**
     * Checks if a client with this exact name is already in the book.
     *
     * @param name the name to check (ignoring upper/lower case)
     * @return true if a client has that name
     */
    public boolean hasClient(String name) {
        return lookUp(name) != null;
    }

    /**
     * Shared loop for findClient() and hasClient().
     *
     * @param name the name to look for (ignoring upper/lower case and extra spaces)
     * @return the matching client, or null if there isn't one
     */
    private Client lookUp(String name) {
        for (Client client : clients) {
            if (client.getName().equalsIgnoreCase(name.trim())) {
                return client;
            }
        }
        return null;
    }

    /**
     * Finds every client whose name contains the search text (ignoring
     * upper/lower case), so "jess" finds Jess Tran, Jessica White, and so on.
     *
     * @param text part of a name to search for
     * @return all matching clients, in the order they were added
     * @throws ClientNotFoundException if no client's name contains the text
     */
    public ArrayList<Client> searchClients(String text) throws ClientNotFoundException {
        String search = text.trim().toLowerCase();
        ArrayList<Client> matches = new ArrayList<Client>();
        for (Client client : clients) {
            if (client.getName().toLowerCase().contains(search)) {
                matches.add(client);
            }
        }
        if (matches.isEmpty()) {
            throw new ClientNotFoundException(text.trim());
        }
        return matches;
    }
}
