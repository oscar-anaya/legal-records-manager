/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * @author Oscar Anaya
 */
package edu.nova.csc223.models;

import java.io.Serializable;
import java.util.Objects;

public record Task(String clientID, int taskID, String taskDescription, boolean isUrgent) implements Serializable, Comparable<Task> {

    /**
     * Compact constructor to validate clientID and taskDescription, ensuring it's not null or blank.
     */
    public Task {

        if (clientID == null || clientID.isBlank()) {
            throw new IllegalArgumentException("Client ID cannot be null or blank.");
        }
        clientID = clientID.trim();

        if (taskID < 1) {
            throw new IllegalArgumentException("Task ID must be greater than 0.");
        }

        if (taskDescription == null || taskDescription.isBlank()) {
            throw new IllegalArgumentException("Task description cannot be null or blank.");
        }
        taskDescription = taskDescription.trim();

    }

    /**
     * Overloaded constructor creates a normal task if urgent not specified
     * @param clientID String
     * @param taskID int. from taskIDCounter
     * @param taskDescription Task description
     */
    public Task(String clientID, int taskID, String taskDescription) {

        this(clientID, taskID, taskDescription, false);
    }

    /**
     * Overridden toString method
     * @return String
     */
    @Override
    public String toString() {
        if (isUrgent == true)
            return "Urgent: " + taskDescription;
        else
            return "Normal: " + taskDescription;
    }

    /**
     * Overloaded equals method. Checks clientID then and taskID
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Task other)) return false;
        return Objects.equals(clientID, other.clientID) && (taskID == other.taskID);
    }

    /**
     * Overloaded hasCode
     */
    @Override
    public int hashCode() {
        return Objects.hash(clientID, taskID);
    }

    /**
     *  Compares by clientID then taskID
     */
    @Override
    public int compareTo(Task other) {
        Objects.requireNonNull(other, "Cannot compare Task to null task");
        int compareResult = this.clientID.compareTo(other.clientID);
        if (compareResult != 0) {
            return compareResult;
        }
        else
            return Integer.compare(this.taskID, other.taskID);
    }
}