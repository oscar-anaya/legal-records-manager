/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * @author Oscar Anaya
 *
 * ClientManager manages the active sequence of Client records in memory
 * //TODO: NEED TO IMPLEMENT SORT METHODS
 */

package edu.nova.csc223.service;

import edu.nova.csc223.collection.SimpleArray;
import edu.nova.csc223.collection.SimpleList;
import edu.nova.csc223.models.Client;

public class ClientManager {

    private final SimpleList<Client> clientList;

    public ClientManager() {
        this.clientList = new SimpleArray<>();
    }

    /**
     * Clears any existing Client records in memory and loads a new sequence of Clients
     *
     * @param newClientList
     */
    public void loadNewSequence(SimpleList<Client> newClientList) {

        if (newClientList == null) {
            throw new IllegalArgumentException("Client list cannot be null.");
        }
        clientList.clear();
        for (int i = 0; i < newClientList.size(); i++) {
            addClient(newClientList.get(i));
        }
    }

    /**
     * Appends a new Client to the end of the sequence
     *
     * @param client
     */
    public void addClient(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Client cannot be null.");
        }
        if (clientList.contains(client)) {
            throw new IllegalArgumentException("Duplicate clientID not allowed: " + client.clientID());
        }
        clientList.add(client);
    }

    /**
     * Returns a Client object from the specified sequence
     * @throws IndexOutOfBoundsException if index is out of bounds
      * @param index int
     * @return Client
     */
        public Client getClient (int index){
            return clientList.get(index);
        }

    /**
     * Removes Client object at the specified index c
     * @throws IndexOutOfBoundsException if index is out of bounds
     * @param index int
     * @return Client
     */
    public Client removeClient(int index) {
        return clientList.remove(index);
    }

    /**
     * Returns a list of Client objects containing the specified String in the name field
     * @param name
     * @return SimpleArray
     */
    public SimpleArray<Client> searchClientName(String name) {

            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Client's name cannot be null or blank.");
            }

            SimpleArray<Client> searchClientList = new SimpleArray<>();
            String query = name.trim().toLowerCase();

            for (int i = 0; i < clientList.size(); i++) {
                Client currentClient = clientList.get(i);
                if (currentClient.name().toLowerCase().contains(query)) {
                    searchClientList.add(currentClient);
                }
            }
            return searchClientList;
        }

    /**
     * Returns number of active Client objects in the sequence
     * @return int
     */
    public int getClientCount() {
        return clientList.size();
    }

    /**
     * Sorts array sequence by Client name
     */
    public void sortByClient(){
        //TODO: Method needs  implemented
    }

    /**
     * Sorts array sequence by Phase Date
     */
    public void sortByPhase(){
        //TODO: Method needs implemented
    }

    /**
     * Sorts array sequence by pending number of medical providers
     */
    public void sortByMedCount(){
        //TODO: Method needs to be implemented
    }

    /**
     * Helper method to search a Client by their unique clientID.
     * @param clientID the ID to search for
     * @return Client match, or null if not found
     */
    public Client searchClientByID(String clientID) {
        if (clientID == null || clientID.isBlank()) {
            return null;
        }
        for (int i = 0; i < clientList.size(); i++) {
            if (clientList.get(i).clientID().equals(clientID)) {
                return clientList.get(i);
            }
        }
        return null;
    }
}
