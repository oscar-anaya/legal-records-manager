/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * @author Oscar Anaya
 */

package edu.nova.csc223.models;

import java.util.Objects;
import edu.nova.csc223.collection.*;

public record Client(String clientID, String doa, String name, String dob, String ssn, String address,
                     String followUpDate, String firm, String phase, String phaseDate, String hashtag,
                     SimpleList<MedicalProvider> medicalProviders) {

   public Client {

       if (clientID == null || clientID.isBlank())
           throw new IllegalArgumentException("Client ID is required.");
       if (doa == null || doa.isBlank())
           throw new IllegalArgumentException("Date of Accident is required.");
       if (name == null || name.isBlank())
           throw new IllegalArgumentException("Client name is required.");
       if (dob == null || dob.isBlank())
           throw new IllegalArgumentException("Client date of birth is required.");
       if (phase == null || phase.isBlank())
           throw new IllegalArgumentException("Phase type is required.");
       if (phaseDate == null || phaseDate.isBlank())
           throw new IllegalArgumentException("Phase date is required.");

       /// Normalize the optional fields below to make sure they are never null
       if (ssn == null)
           ssn = "";
       if (address == null)
           address = "";
       if (followUpDate == null)
           followUpDate = "";
       if (firm == null)
           firm = "";
       if (hashtag == null)
           hashtag = "";
       if (medicalProviders == null)
           medicalProviders = new SimpleArray<>();
       else {
           SimpleList<MedicalProvider> medicalProvidersCopy = new SimpleArray<>();
           for (int i = 0; i < medicalProviders.size(); i++) {
               medicalProvidersCopy.add(medicalProviders.get(i));
           }
           medicalProviders = medicalProvidersCopy;
       }
   }

    /**
     * Overloaded constructor. Created so i can add a List in the main compact constructor and use as a global parameter
     */
    public  Client(String clientID, String doa, String name, String dob, String ssn, String address, String followUpDate, String firm, String phase, String phaseDate, String hashtag) {
        this(clientID, doa, name, dob, ssn, address, followUpDate, firm, phase, phaseDate, hashtag, new SimpleArray<>());

        }

        /**
         *Counter for number of medical providers
         *
         * @return int
         */
       public int getNumMedItems() {
            return medicalProviders.size();
        }

    /**
     * Add a medical provider object to the client
     * An alternative would've been creating a separate hashmap for the providers, but i need to preserve differences like status and notes
     */
    public void addMedProvider(MedicalProvider provider) {
        Objects.requireNonNull(provider, "provider cannot be null");
        medicalProviders.add(provider);
    }

    /**
     * Removes a medical provider object from the Client
     * @return MedicalProvider object.
     */
    public MedicalProvider removeMedProvider(int index) {
        if (medicalProviders.size() <= 1) {
            throw new IllegalStateException("A client must retain at least one pending medical provider. Proceed to remove Client instead.");
        }
        return medicalProviders.remove(index);
    }

    /**
     * toString() method override.
     *
     * @return String
     */
    @Override
    public String toString() {

        return name + " DOA: " + doa;
    }

    /**
     *Compares two Client objects based on their unique clientID
     *
     * @param o   the reference object with which to compare.
     * @return boolean
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Client other)) return false;
        return Objects.equals(clientID, other.clientID);
    }

    /**
     * Generates hashcode based on clientID
     *
     * @return
     */
    @Override
    public int hashCode() {
        return Objects.hash(clientID);
    }
}
