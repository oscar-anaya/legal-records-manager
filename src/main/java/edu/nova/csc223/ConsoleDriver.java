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

public class ConsoleDriver {

    public static void main(String[] args) {

        System.out.println("Progressive Software Development Project: Legal Records Manager");

        ConsoleController.runApp("sample report.xlsx");
    }
}
