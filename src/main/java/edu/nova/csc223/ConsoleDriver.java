/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * @author Oscar Anaya
 *
 * Driver for the ConsoleController
 */
package edu.nova.csc223;

import edu.nova.csc223.controllers.ConsoleController;
import edu.nova.csc223.controllers.TaskConsoleController;
import edu.nova.csc223.service.ClientManager;
import edu.nova.csc223.service.TaskManager;
import java.util.Scanner;

public class ConsoleDriver {

    public static void main(String[] args) {

        System.out.println("Progressive Software Development Project: Legal Records Manager");

        Scanner scnr = new Scanner(System.in);
        ClientManager clientManager = new ClientManager();
        TaskManager taskManager = new TaskManager();

        TaskConsoleController taskController = new TaskConsoleController(taskManager, clientManager, scnr);
        ConsoleController consoleController = new ConsoleController(clientManager, taskController, scnr);

        consoleController.runApp("sample report.xlsx");

        scnr.close();
    }
}
