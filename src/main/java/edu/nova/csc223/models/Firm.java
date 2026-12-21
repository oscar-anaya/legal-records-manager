/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * @author Oscar Anaya
 *
 * Enum for the Firms
 */
package edu.nova.csc223.models;

public enum Firm {
    LAWFTY("Lawfty"),
    LM_LAW("LM Law"),
    EMPTY("");

    private final String value;

    /**
     * Enum constructor
     * @param value
     */
    Firm(String value) {
        this.value = value;
    }

    /**
     * Validates Firm name
     * @param firmInput
     * @return Enum constant
     */
    public static Firm fromValue(String firmInput) {

        if (firmInput == null || firmInput.isBlank()) {
            return EMPTY;
        }

        Firm[] firms = values();

        for (int i = 0; i < firms.length; i++)
            if (firms[i].value.equalsIgnoreCase(firmInput.trim()))
                return firms[i];

        throw new IllegalArgumentException("Unknown firm in report: " + firmInput);
    }

    /**
     * Returns validated firm name
     * @return value
     */
    @Override
    public String toString() {
        return value;
    }
}