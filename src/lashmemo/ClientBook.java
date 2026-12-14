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

    /** @return all clients */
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
        for (Client client : clients) {
            if (client.getName().equalsIgnoreCase(name.trim())) {
                return client;
            }
        }
        // Went through every client with no match
        throw new ClientNotFoundException(name);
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
