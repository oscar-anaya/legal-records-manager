package edu.nova.csc223.service;
/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * @author Oscar Anaya
 * TODO: Consider addNormalTask and addUrgentTask for deletion. No longer needed
 */
import edu.nova.csc223.collection.DoublyLinkedDeque;
import edu.nova.csc223.collection.SimpleDeque;
import edu.nova.csc223.collection.SimpleArray;
import edu.nova.csc223.models.Task;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class TaskManager {
    private final SimpleDeque<Task> taskList;
    private static final String TASKS_SAVE_FILE = "data/taskList.dat";
    private int taskIDCounter = 1;

    /**
     * Default constructor
     * taskIDCounter and taskList loaded from TASKS_SAVE_FILE or defaulted to: 1, empty DoublyLInkedDeque
     */
    public TaskManager() {

        this.taskList = loadTaskList();
    }

    /**
     * Views the current task
     * @return Task
     */
    public Task viewTask() {

        return taskList.peekFirst();
    }

    /**
     * Marks current task complete and saves taskList to the drive.
     * @return Task
     */
    public Task completeTask() {
        Task completedTask = taskList.removeFirst();
        saveTaskList();
        return completedTask;
    }

    //TODO: Consider for deletion. No longer needed
    /**
     * Adds a normal task

    public void addNormalTask(Task task) {

        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }

        taskList.addLast(task);
    }


     * Adds an urgent task

    public void addUrgentTask(Task task) {

        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }

        taskList.addFirst(task);
    }


     * Helper method for the taskID counter
     * @return int taskIDCounter

    public int taskIDCount() {

    return taskIDCounter;
    }

     */

    /**
     * Returns int with number of pending tasks
     * @return int
     */
    public int taskCount() {

        return taskList.size();
    }

    /**
     * Clears the current task list
     */
    public void eraseTaskList(){

        taskList.clear();
        taskIDCounter = 1;
        saveTaskList();
    }

    /**
     * Iterates through all pending tasks in the Deque to return a SimpleArray of the pending tasks
     * @return tasks SimpleArray
     */
    public SimpleArray<Task> getAllTasks() {
        SimpleArray<Task> taskArray = new SimpleArray<>();
        int count = taskList.size();

        for (int i = 0; i < count; i++) {
            Task currentTask = taskList.removeFirst();
            taskArray.add(currentTask);
            taskList.addLast(currentTask);
        }

        return taskArray;
    }

    /**
     * Helper method to create a Task object and add to taskList
     * @param clientID String value
     * @param taskDescription String describing the task
     * @param isUrgent if True, Task is marked urgent and added at the top of the deque
     */
    public void createTask(String clientID, String taskDescription, boolean isUrgent) {

        //clientID and taskDescription validated in Task compact constructor
        Task newTask = new Task(clientID, taskIDCounter, taskDescription, isUrgent);
        taskIDCounter++;

        if(isUrgent)
            taskList.addFirst(newTask);
        else
            taskList.addLast(newTask);

        saveTaskList();
    }

    /**
     * Helper method to save the taskIDCounter and taskList to hard drive
     */
    private void saveTaskList() {
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(Path.of(TASKS_SAVE_FILE)))) {
            out.writeInt(taskIDCounter);
            out.writeObject(taskList);
        } catch (IOException e) {
            throw new RuntimeException("Could not save tasks: " + e.getMessage(), e);
        }
    }

    /**
     * Helper method to load taskIDCounter and taskList from hard drive
     * @return DoublyLinkedDeque taskList
     */
    private DoublyLinkedDeque<Task> loadTaskList() {
        Path path = Path.of(TASKS_SAVE_FILE);
        if (!Files.exists(path)) {
            this.taskIDCounter = 1;
            return new DoublyLinkedDeque<>();
        }
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(path))) {
            this.taskIDCounter = in.readInt();
            return (DoublyLinkedDeque<Task>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Could not load tasks: " + e.getMessage(), e);
        }
    }
}
