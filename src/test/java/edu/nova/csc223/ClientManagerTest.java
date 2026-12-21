/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * JUnit Testing for the Service Component
 * @author Oscar Anaya
 */
package edu.nova.csc223;

import edu.nova.csc223.collection.SimpleArray;
import edu.nova.csc223.collection.SimpleList;
import edu.nova.csc223.models.Client;
import edu.nova.csc223.models.Firm;
import edu.nova.csc223.models.Phase;
import edu.nova.csc223.models.MedicalProvider;
import edu.nova.csc223.service.ClientManager;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

    class ClientManagerTest {

        /**
         * Constructor for Sample Client and medical provider
         * @param id clientID
         * @param name client's name
         * @return client
         */
        private Client createSampleClient(String id, String name) {
            Client client = new Client(id, "01/15/2025", name, "12/14/1987", "123-45-6789",
                    name + "\n123 Elden St\nHerndon, VA", "02/01/2025", Firm.fromValue("Lawfty"), Phase.fromValue("Records & Bills"), "01/15/2026", "#BigCase");
            client.addMedProvider(new MedicalProvider("Patient First", "01/21/2026",
                    "Patient First\n123 Alabama Dr\nHerndon, VA", "555-555-5555", "email@yahoo.com", "", ""));
            return client;
        }

        /**
         * Tests to make sure a new ClientManager starts empty and throws error for invalid index access
         */
        @Test
        void newManagerStartsEmpty() {
            ClientManager sequence = new ClientManager();

            assertEquals(0, sequence.getClientCount());
            assertThrows(IndexOutOfBoundsException.class, () -> sequence.getClient(0));
        }

        /**
         * Tests to make sure order is preserved when appending new Clients
         */
        @Test
        void addClientPreservesOrder() {
            ClientManager sequence = new ClientManager();
            Client c1 = createSampleClient("1001", "Juan Alvarez");
            Client c2 = createSampleClient("1002", "Jose Ortega");

            sequence.addClient(c1);
            sequence.addClient(c2);

            assertEquals(2, sequence.getClientCount());
            assertEquals(c1, sequence.getClient(0));
            assertEquals(c2, sequence.getClient(1));
        }

        /**
         * Tests to make sure exception is thrown for attempting to add a null or a duplicate client.
         */
        @Test
        void addNullOrDuplicateClientThrowsException() {
            ClientManager sequence = new ClientManager();
            Client c1 = createSampleClient("1001", "Juan Alvarez");
            Client duplicateId = createSampleClient("1001", "Jose Ortega");

            sequence.addClient(c1);

            assertThrows(IllegalArgumentException.class, () -> sequence.addClient(null));
            assertThrows(IllegalArgumentException.class, () -> sequence.addClient(duplicateId));
            assertEquals(1, sequence.getClientCount());
        }

        /**
         * Tests to make sure removing one Client preserves the order of the rest of the sequence
         */
        @Test
        void removeClientPreservesOrder() {
            ClientManager sequence = new ClientManager();
            Client c1 = createSampleClient("1001", "Juan Alvarez");
            Client c2 = createSampleClient("1002", "Jose Ortega");
            Client c3 = createSampleClient("1003", "Oscar Anaya");

            sequence.addClient(c1);
            sequence.addClient(c2);
            sequence.addClient(c3);

            Client removed = sequence.removeClient(1);

            assertEquals(c2, removed);
            assertEquals(2, sequence.getClientCount());
            assertEquals(c1, sequence.getClient(0));
            assertEquals(c3, sequence.getClient(1));
        }

        /**
         * Tests to make sure previous Clients are cleared before starting a new sequence
         */
        @Test
        void loadNewSequenceReplacesExistingClients() {
            ClientManager sequence = new ClientManager();
            Client c1 = createSampleClient("1001", "Juan Alvarez");
            Client c2 = createSampleClient("1002", "Jose Ortega");
            Client c3 = createSampleClient("1003", "Oscar Anaya");

            sequence.addClient(c1);

            SimpleList<Client> newSequence = new SimpleArray<>();
            newSequence.add(c2);
            newSequence.add(c3);

            sequence.loadNewSequence(newSequence);

            assertEquals(2, sequence.getClientCount());
            assertEquals(c2, sequence.getClient(0));
            assertEquals(c3, sequence.getClient(1));
            assertThrows(IllegalArgumentException.class, () -> sequence.loadNewSequence(null));
        }
    }
