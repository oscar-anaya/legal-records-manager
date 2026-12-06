/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * @author Oscar Anaya
 *
 * ClientManager manages the active sequence of Client records in memory
 * //TODO: NEED TO IMPLEMENT SEARCH NAME, AND ALSO SORT METHODS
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
      * @param index int
     * @return Client
     */
        public Client getClient (int index){
            return clientList.get(index);
        }

    /**
     * Removes Client object at the specified index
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
    public SimpleArray searchClientName(String name) {
        //TODO: Method needs to be implemented
        return null;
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
}
