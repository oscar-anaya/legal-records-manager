/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * @author Oscar Anaya
 */

package edu.nova.csc223.models;

public enum RequestType {
    BILLS("Billing Records"),
    RECORDS("Medical Records"),
    RECORDS_AND_BILLS("Medical Records and Bills");

    private final String displayLetterType;

    RequestType(String displayLetterType) {
        this.displayLetterType = displayLetterType;
    }

    public String getDisplayLetterType() {
        return displayLetterType;
    }
}
