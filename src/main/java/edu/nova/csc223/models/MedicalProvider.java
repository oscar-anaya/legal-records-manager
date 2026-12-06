/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * @author Oscar Anaya
 */

package edu.nova.csc223.models;

public record MedicalProvider(String name, String ordered, String address, String fax, String email, String notes, String instructions) {
    public MedicalProvider {

        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Medical Provider name is required.");

        /// Normalize the optional fields below to make sure they are never null
        if (ordered == null)
            ordered = "";
        if (address == null)
            address = "";
        if (fax == null)
            fax = "";
        if (email == null)
            email = "";
        if (notes == null)
            notes = "";
        if (instructions == null)
            instructions = "";
    }

    /**
     * toString method override
     *
     * @return String
     */
    @Override
    public String toString() {

        String output = "Date ordered: " + ordered + "\n" + address + "\nFax: " + fax + "\nEmail: "+ email + "\n";

        return output;
    }
}
