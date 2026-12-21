/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * @author Oscar Anaya
 *
 * Enum for the Phases
 */

package edu.nova.csc223.models;

public enum Phase {
    RECORDS_BILLS("Records & Bills"),
    TREATMENT("In Treatment *R&B"),
    DEMAND("Demand*R&B"),
    LITIGATION("Litigation*R&B");

    private final String value;

    /**
     * Enum constructor
     * @param value
     */
    Phase(String value) {
        this.value = value;
    }

    /**
     * Validates Phase name
     * @param phaseInput
     * @return Enum constant
     */
    public static Phase fromValue(String phaseInput) {

        if (phaseInput == null || phaseInput.isBlank()) {
            throw new IllegalArgumentException("Phase cannot be null or blank.");
        }

        Phase[] phases = values();

        for (int i = 0; i < phases.length; i++)
            if (phases[i].value.equalsIgnoreCase(phaseInput.trim()))
                return phases[i];

        throw new IllegalArgumentException("Unknown phase in report: " + phaseInput);
    }

    /**
     * Returns validated phase name
     * @return value
     */
    @Override
    public String toString() {
        return value;
    }
}