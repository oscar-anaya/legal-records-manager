/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * @author Oscar Anaya
 * <p>
 * Console controller for Task Manager. Stores user tasks in a deck. Low-priority tasks added to the tail.
 * High-priority tasks added to the head and pops the first task in the head.
 */

package edu.nova.csc223.controllers;

import edu.nova.csc223.collection.SimpleArray;
import edu.nova.csc223.models.Client;
import edu.nova.csc223.models.Task;
import edu.nova.csc223.service.ClientManager;
import edu.nova.csc223.service.TaskManager;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class TaskConsoleController {
    private TaskManager taskManager;
    private ClientManager clientManager;
    private final Scanner scnr;

    /**
     * Constructor for the TaskConsoleController
     * @param taskManager
     * @param clientManager
     * @param scnr
     */
    public TaskConsoleController(TaskManager taskManager, ClientManager clientManager, Scanner scnr) {
        if (taskManager == null) {
            throw new IllegalArgumentException("taskManager cannot be null");
        }
        this.taskManager = taskManager;

        if (clientManager == null) {
            throw new IllegalArgumentException("clientManager cannot be null");
        }
        this.clientManager = clientManager;

        if (scnr == null) {
            throw new IllegalArgumentException("scanner cannot be null");
        }
        this.scnr = scnr;
    }

    public void run() {

        while (true) {

            if (taskManager.taskCount() < 1)
                System.out.println("\nNo pending tasks at this moment.\n");
            else {
                Client client = clientManager.searchClientByID(taskManager.viewTask().clientID());
                if (client != null) {
                    System.out.println("\nCurrent task is " + taskManager.viewTask().toString() +
                            " for " + client.name() + ".\n" +
                            "There are " + taskManager.taskCount() + " pending tasks at this moment.\n");                }
                else
                    System.out.println("\nCurrent task is " + taskManager.viewTask().toString() +
                            " for Client ID# " + taskManager.viewTask().clientID() + ". Client not found.\n" +
                            "There are " + taskManager.taskCount() + " pending tasks at this moment.\n");
            }

            System.out.println("Please enter a choice: \n" +
                    "A. Enter a new task. \n" +
                    "B. Enter a new task - Marked URGENT.\n" +
                    "C. Mark the current task as Completed.\n" +
                    "D. Clear the list from all pending tasks.\n" +
                    "V. View all pending tasks.\n" +
                    "E. Exit");

            String userResponse = scanText();
            char choice = userResponse.trim().toUpperCase().charAt(0);

            switch (choice) {
                case 'A' -> {
                    System.out.println("Adding normal task...");
                    String clientID = clientIDFromUserInput();
                    System.out.print("Please enter the new task: ");
                    String newTask = scanText();
                    taskManager.createTask(clientID, newTask, false);
                }
                case 'B' -> {
                    System.out.println("Adding urgent task...");
                    String clientID = clientIDFromUserInput();
                    System.out.print("Please enter an Urgent new task to add: ");
                    String newTask = scanText();
                    taskManager.createTask(clientID, newTask, true);
                }
                case 'C' -> {
                    try {
                        taskManager.completeTask();
                        System.out.println("The current task has been marked Completed.");
                    } catch (NoSuchElementException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 'D' -> {
                    taskManager.eraseTaskList();
                    System.out.println("All tasks have been erased from the list.");
                }
                case 'V' -> {
                    SimpleArray<Task> taskArray = taskManager.getAllTasks();
                    if (taskArray.isEmpty()) {
                        System.out.println("No pending tasks.");
                    } else {
                        System.out.println("All Pending Tasks:");
                        for (int i = 0; i < taskArray.size(); i++) {
                            Task currentTask = taskArray.get(i);
                            Client currentClient = clientManager.searchClientByID(currentTask.clientID());
                            if (currentClient != null) {
                                System.out.println((i + 1) + ". " + currentTask.toString() + " for " + currentClient.name() + ".");
                            }
                            else
                                System.out.println((i + 1) + ". " + currentTask.toString() + " for Client ID# " + currentTask.clientID() + ". Client not found.");
                        }
                    }
                }
                case 'E' -> {
                    System.out.println("Returning to the main menu ...");
                    return;
                }
                default -> {
                    System.out.println("Please enter a valid choice.");
                }
            }
        }

    }

    /**
     * Helper method to receive text input from User
     */
    private String scanText() {

        while (true) {

            String userInput = scnr.nextLine().trim();
            if (userInput.isEmpty())
                System.out.println("You entered an empty response. Please try again: ");
            else
                return userInput;
        }
    }

    /**
     * Helper method to obtain clientID from user input
     */
    private String clientIDFromUserInput() {

        while (true) {

            System.out.print("Please enter client's name: ");
            String userInput = scanText();
            SimpleArray<Client> usersFound = clientManager.searchClientName(userInput);

            if (usersFound.size() == 1)
                return usersFound.get(0).clientID();
            else if (usersFound.isEmpty())
                System.out.println("No clients matched the name. Please try again: ");
            else {
                System.out.println("Multiple clients found.");
                for (int i = 0; i < usersFound.size(); i++)
                    System.out.println((i + 1) + ". " + usersFound.get(i).name());

                while (true) {
                    System.out.println("Please enter a valid choice number between 1 and " + usersFound.size() + ": ");

                    //Try-catch in case user enters non-integer text
                    try {

                        int clientIndex = Integer.parseInt(scnr.nextLine().trim());

                            if (clientIndex < 1 || clientIndex > usersFound.size()) {
                                System.out.println("Invalid choice.");
                                continue;
                            }
                            return usersFound.get(clientIndex - 1).clientID();

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input.");
                    }
                }
            }
        }
    }
}

