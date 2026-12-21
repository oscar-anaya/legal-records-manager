/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * @author Oscar Anaya
 * <p>
 * ConsoleDriver runs the application on the console
 * //TODO: sortClientList(),  clientMenu(): print letters
 *
 */
package edu.nova.csc223.controllers;

import edu.nova.csc223.collection.SimpleArray;
import edu.nova.csc223.collection.SimpleList;
import edu.nova.csc223.models.Client;
import edu.nova.csc223.models.Firm;
import edu.nova.csc223.models.MedicalProvider;
import edu.nova.csc223.models.Phase;
import edu.nova.csc223.service.ClientManager;
import edu.nova.csc223.utilities.ClientRepository;
import edu.nova.csc223.utilities.ExcelParser;

import java.util.Scanner;

public class ConsoleController {
    private final ClientManager clientManager;
    private final TaskConsoleController taskConsoleController;
    private final Scanner scnr;

    /**
     * ConsoleController constructor
     */
    public ConsoleController(ClientManager clientManager, TaskConsoleController taskConsoleController, Scanner scnr) {
        this.clientManager = clientManager;
        this.taskConsoleController = taskConsoleController;
        this.scnr = scnr;
    }

        /**
     * Main method. Prompts user to run a command inside a loop
     * @param reportName
     */
    public void runApp(String reportName) {
        ClientRepository repo = new ExcelParser();
        SimpleList<Client> clientList = repo.readReport(reportName);

        clientManager.loadNewSequence(clientList);
        System.out.println("...Client sequence has been loaded.");
        boolean runMainLoop = true;

        while (runMainLoop) {

            System.out.println("\nEnter menu choice:\n" +
                    "1. Display client list\n" +
                    "2. Client details\n" +
                    "3. Search Client\n" +
                    "4. Sort Client list\n" +
                    "5. Add new client\n" +
                    "6. Remove client\n" +
                    "7. Open the Task Manager\n" +
                    "8. Exit\n");

           int userResponse = scanUserInt(8);

            switch (userResponse) {
                case 1 -> displayClientList();
                case 2 -> clientDetails();
                case 3 -> searchClient();
                case 4 -> sortClientList();
                case 5 -> addNewClient();
                case 6 -> removeClient();
                case 7 -> taskConsoleController.run();
                case 8 -> {
                    System.out.println("Exiting...");
                    runMainLoop = false;
                }
                default -> System.out.println("The menu choice you entered is invalid.");
            }
        }
    }

    /**
     * 1. Displays list of Clients
     */
    public void displayClientList() {
        System.out.println(clientManager.getClientCount() + " Total Clients:");

        System.out.println("\n" + String.format("%-4s %-24s %-19s %-11s %-15s %-11s", "", "Client", "|Phase","|Phase Date", "|Count of Meds", "|Task Due Date"));

        for (int i = 0; i < clientManager.getClientCount(); i++) {
            Client client = clientManager.getClient(i);
            System.out.println(String.format("%-4s %-25s %-19s %-11s %-15s %-11s", i + 1, client.name(), client.phase(), client.phaseDate(), client.getNumMedItems(), client.followUpDate()));
        }
    }

    /**
     * 2. Opens the Client submenu
     */
    public void clientDetails() {

        //Validate clientManager size: clientManager must not be empty
        if (clientManager.getClientCount() == 0) {
            System.out.println("Client list is empty.");
            return;
        }
        else
            System.out.println("Enter number of the client to open details: ");

        int userResponse = scanUserInt(clientManager.getClientCount());

        Client client = clientManager.getClient(userResponse - 1);

        clientMenu(client);
    }

    /**
     * 3. Search clientManager for matching client names and display the result
     */
    public void searchClient() {
        if (clientManager.getClientCount() == 0) {
            System.out.println("Client list is empty.");
            return;
        }

        System.out.print("Enter client name to search: ");
        String userSearch = scanText();
        SimpleArray<Client> searchList = clientManager.searchClientName(userSearch);

        if (searchList.isEmpty()) {
            System.out.println(userSearch + " not found in the Client list.");
            return;
        }

        System.out.println("\nFound " + searchList.size() + " matching client(s):");
        System.out.println(String.format("%-4s %-24s %-19s %-11s %-15s %-11s", "", "Client", "|Phase", "|Phase Date", "|Count of Meds", "|Task Due Date"));

        for (int i = 0; i < searchList.size(); i++) {
            Client searchClient = searchList.get(i);
            int searchClientIndex = 0;

            for (int j = 0; j < clientManager.getClientCount(); j++) {
                if (clientManager.getClient(j).equals(searchClient)) {
                    searchClientIndex = j;
                    break;
                }
            }
            System.out.println(String.format("%-4s %-25s %-19s %-11s %-15s %-11s",
                    searchClientIndex + 1, searchClient.name(), searchClient.phase(), searchClient.phaseDate(), searchClient.getNumMedItems(), searchClient.followUpDate()));
        }
    }


    /**
     * 4. Sorts client list by name, phase date or medical provider count.
     */
    public void sortClientList() {
        //Validate clientManager size: clientManager must not be empty
        if (clientManager.getClientCount() == 0) {
            System.out.println("Client list is empty.");
            return;
        }
        System.out.println("Sorting Client list:");
        //TODO: COMPLETE METHOD NEXT MODULE
    }

    /**
     * 5. Adds a new Client to the list
     */
    public void addNewClient() {
        System.out.println("Please enter information for the new client:");

        try {
            System.out.print("Client ID: ");
            String clientID = scanText();
            System.out.print("Date of Accident: ");
            String doa = scanDate(true);
            System.out.print("Client Name: ");
            String name = scanText();
            System.out.print("Date of Birth: ");
            String dob = scanDate(true);
            System.out.print("Social Security Number, or Enter if none: ");
            String ssn = scanSSN();
            System.out.print("Phase type(Records & Bills, In Treatment *R&B, Demand*R&B, Litigation*R&B): ");
            Phase phase = scanPhase();
            System.out.print("Phase Date: ");
            String phaseDate = scanDate(true);
            System.out.print("Address Line 1 (Street): ");
            String address = name + "\n" + scnr.nextLine().trim() + "\n";
            System.out.print("Address Line 2 (City, State, ZIP): ");
            address = address + scnr.nextLine().trim();
            System.out.print("Enter Follow-up date, or Enter if none: ");
            String followUpDate = scanDate(false);
            System.out.print("Enter Law Firm (LM Law or Lawfty): ");
            Firm lawFirm = scanLawFirm();
            System.out.print("First Hashtag (or Enter if none): #");
            String hashtag = scanHashtag();

            Client newClient = new Client(clientID,doa,name,dob,ssn,address, followUpDate, lawFirm, phase,phaseDate,hashtag);

            addMedicalProviders(newClient);

            clientManager.addClient(newClient);
            System.out.println("Added client: " + newClient.name() + ". Total clients: " + clientManager.getClientCount());

        } catch (IllegalArgumentException e) {
            System.out.println("Could not add client: " + e.getMessage());
        }
    }

    /**
     * 6. Removes a client from the list
     */
    public void removeClient() {

        //Validate clientManager size: clientManager must not be empty
        if (clientManager.getClientCount() == 0) {
            System.out.println("Client list is empty.");
            return;
        }
        else
            System.out.println("Enter number of the client to be removed: ");

        int userResponse = scanUserInt(clientManager.getClientCount());

        Client client = clientManager.removeClient(userResponse - 1);

        System.out.println("Removed client: " + client.name());
    }

    /**
     * Sub-menu for Client details. Update medical providers, print letter.
     */
    public void clientMenu(Client client) {

        while (true) {
            System.out.println("\n=== Client: " + client.name() + " ===\nDate of Incident: " + client.doa() + "\n");

            for (int i = 0; i < client.getNumMedItems(); i++) {
                System.out.println("Provider # " + (i + 1) + "\n" + client.medicalProviders().get(i).toString());
            }

            System.out.println("Please enter menu choice: \n" +
                    "1. Add Medical Provider\n" +
                    "2. Remove Medical Provider\n" +
                    "3. Print Letter\n" +
                    "4. Exit to Main menu\n");

            int userResponse = scanUserInt(4);

            switch (userResponse) {
                case 1 -> addMedicalProviders(client);
                case 2 -> {
                    System.out.println("Select medical provider to be removed: ");

                    try {
                        int providerIndex = scanUserInt(client.getNumMedItems()) - 1;
                        MedicalProvider removedProvider = client.removeMedProvider(providerIndex);

                        System.out.println("Removed medical provider: " + removedProvider.name());
                    }
                    catch (IllegalStateException e) {
                        System.out.println("Could not remove medical provider: " + e.getMessage());
                    }
                }
                case 3 ->
                    //TODO: PRINT LETTERS
                        System.out.println("To be implemented later");
                case 4 -> {
                    return;
                }
                default -> System.out.println("Menu option is invalid.");
            }
        }
    }

    /**
     * Add medical providers for new and existing Clients
     * @param client
     */
    public void addMedicalProviders(Client client) {

        while (true) {
            System.out.print("Do you want to add a new Medical Provider for " + client.name() + "? (Y/N): ");
            String userInput = scnr.nextLine().trim().toUpperCase();
            if (userInput.isEmpty()) {
                System.out.println("Please enter Y or N: ");
                continue;
            }
            char addProviderResponse = userInput.charAt(0);

            switch (addProviderResponse) {
                case 'Y' -> {
                    System.out.println("Please enter information for the new medical provider: ");

                    try {
                        System.out.print("Medical provider name: ");
                        String name = scanText();
                        System.out.print("Date ordered: ");
                        String dateOrdered = scanDate(true);
                        System.out.print("Address Line 1 (Street): ");
                        String address = name + "\n" + scnr.nextLine().trim() + "\n";
                        System.out.print("Address Line 2 (City, State, ZIP): ");
                        address = address + scnr.nextLine().trim();
                        System.out.print("Fax (xxx-xxx-xxxx format, or Enter if none): ");
                        String fax = scanTel();
                        System.out.print("Email (or Enter if none): ");
                        String email = scnr.nextLine().trim();
                        System.out.print("Notes (or Enter if none): ");
                        String notes = scnr.nextLine().trim();
                        System.out.print("Instructions (or Enter if none): ");
                        String instructions = scnr.nextLine().trim();

                        MedicalProvider newProvider = new MedicalProvider(name, dateOrdered, address, fax, email, notes, instructions);

                        client.addMedProvider(newProvider);

                        System.out.println("Added medical provider: " + name);

                    } catch (IllegalArgumentException e) {
                        System.out.println("Could not add medical provider: " + e.getMessage());
                    }
                }
                case 'N' -> {
                    if (client.getNumMedItems() == 0)
                        System.out.println("Clients must have at least one medical provider.");
                    else
                        return;
                }

                default -> System.out.println("Please enter a valid option, Y or N: ");
            }
        }
    }

    /**
     * Helper method to validate user input for fields that contains required text
     * @return userInput
     */
    private String scanText(){

        while (true) {

            String userInput = scnr.nextLine().trim();
            if (userInput.isEmpty())
                System.out.println("Field is required.");
            else
                return userInput;
        }
    }

    /**
     * Helper method to validate dates from user Input. True if date is required, False if not required.
     * @param dateRequired boolean - True if date is required
     * @return String date
     */
    private String scanDate(boolean dateRequired) {

        while (true) {
            String userInput = scnr.nextLine().trim();
            if (userInput.isEmpty() && !dateRequired) {
                return "";
            }
            if (userInput.matches("\\d{2}/\\d{2}/\\d{4}")) {
                return userInput;
            }
            System.out.println("Invalid date. Please use MM/DD/YYYY format: ");
        }
    }

    /**
     * Helper method to validate ssn from user input
     * @return userInput
     */
    private String scanSSN() {
        while (true) {
            String userInput = scnr.nextLine().trim();
            if (userInput.isEmpty()) {
                return "";
            }
            if (userInput.matches("\\d{3}-\\d{2}-\\d{4}")) {
                return userInput;
            }
            System.out.print("Invalid SSN. Please use XXX-XX-XXXX format (i.e., 123-45-6789), or Enter if none: ");
        }
    }

    /**
     * Helper method to validate phone number or fax from user input
     * @return userInput
     */
    private String scanTel() {
        while (true) {
            String userInput = scnr.nextLine().trim();
            if (userInput.isEmpty()) {
                return "";
            }
            if (userInput.matches("\\d{3}-\\d{3}-\\d{4}")) {
                return userInput;
            }
            System.out.print("Invalid number. Please use XXX-XxX-XXXX format (i.e., 123-456-7890), or press Enter if none: ");
        }
    }

    /**
     * Helper method to scan and validate the Phase name.
     * @return String userInput
     */
    private Phase scanPhase() {
        while (true) {
            String userInput = scnr.nextLine().trim();
            try {
                return Phase.fromValue(userInput);
            } catch (IllegalArgumentException e) {
                System.out.print("Invalid Phase. Please enter Records & Bills, In Treatment *R&B, Demand*R&B or Litigation*R&B: ");
            }
        }
    }

    /**
     * Helper method to scan and validate the Law firm name.
     * @return String userInput
     */
    private Firm scanLawFirm() {
        while (true) {
            String userInput = scnr.nextLine().trim();
            try {
                return Firm.fromValue(userInput);
            } catch (IllegalArgumentException e) {
            System.out.print("Invalid Law Firm. Please enter Lawfty or LM Law: ");
        }
        }
    }

    /**
     * Helper method to enter Hashtags, if any. Enter when done
     * @return userInput
     */
    private String scanHashtag() {
        String hashtagString = "";
        String userInput = scnr.nextLine().trim();

        while (true) {
            if (userInput.isEmpty() && hashtagString.isEmpty()) {
                return "";
            }
            else if (userInput.isEmpty()) {
                return hashtagString;
            }
            else {
                hashtagString += "#" + userInput + "\n";
            }
            System.out.print("Enter next Hashtag, or just press Enter when done: #");
            userInput = scnr.nextLine().trim();
        }
    }

    /**
     * Helper method to get a valid user int input for Client index or menu. Argument is size of menu or Client list
     * @return int index
     */
    public int scanUserInt(int listSize){

        while (true) {

            String userInput = scnr.nextLine().trim();

            if (userInput.isEmpty()) {
                System.out.println("Please enter a valid number");
                continue;
            }
            //Try-catch in case user enters non-integer text
            try {
                int userResponse = Integer.parseInt(userInput);

                if (userResponse < 1) {
                    System.out.println("Please enter a valid number");
                    continue;
                }

                if (userResponse > listSize) {
                    System.out.println("Please enter a valid number between 1 and " + listSize + ": ");
                    continue;
                }

               return userResponse;
            }
            catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and " + listSize + ": ");
            }
        }
    }
}
