/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * JUnit Testing for the Sequence Structure
 * @author Oscar Anaya
 */
package edu.nova.csc223;

import static org.junit.jupiter.api.Assertions.*;

import edu.nova.csc223.collection.SimpleArray;
import edu.nova.csc223.collection.SimpleList;
import org.junit.jupiter.api.Test;

class SimpleArrayTest {

    /**
     * Default-capacity Constructor
     */
    private SimpleList<String> createSequence() {

        return new SimpleArray<>(0);
    }

    /**
     * Explicit-capacity Constructor
     *
     * @param initialCapacity int value
     * @return ArraySequentialCollection of initalCapacity initial capacity
     */
    private SimpleList<String> createSequence(int initialCapacity) {

        return new SimpleArray<>(initialCapacity);
    }

    /**
     * New collection is empty.
     */
    @Test
    void newListIsEmpty() {
        SimpleList<String> collection = createSequence();

        assertEquals(0, collection.size());
        assertTrue(collection.isEmpty());
    }

    /**
     * Append one element.
     * Append several elements and preserve order.
     */
    @Test
    void appendPreservesOrder() {
        SimpleList<String> collection = createSequence();

        collection.add("A");
        collection.add("B");
        collection.add("C");

        assertEquals(3, collection.size());
        assertEquals("A", collection.get(0));
        assertEquals("B", collection.get(1));
        assertEquals("C", collection.get(2));
    }

    /**
     * Insert at the beginning.
     */
    @Test
    void insertAtBeginningPreservesOrder() {
        SimpleList<String> collection = createSequence();

        collection.add("B");
        collection.add("C");
        collection.add(0, "A");

        assertEquals(3, collection.size());
        assertEquals("A", collection.get(0));
        assertEquals("B", collection.get(1));
        assertEquals("C", collection.get(2));
    }

    /**
     * Insert in the middle.
     */
    @Test
    void insertionInMiddlePreservesOrder() {
        SimpleList<String> collection = createSequence();

        collection.add("A");
        collection.add("C");
        collection.add("D");

        collection.add(1, "B");

        assertEquals(4, collection.size());
        assertEquals("A", collection.get(0));
        assertEquals("B", collection.get(1));
        assertEquals("C", collection.get(2));
        assertEquals("D", collection.get(3));
    }

    /**
     * Insert at the current size.
     */
    @Test
    void insertAtCurrentSizeAppends() {
        SimpleList<String> collection = createSequence();

        collection.add("A");
        collection.add(1, "B");

        assertEquals(2, collection.size());
        assertEquals("B", collection.get(1));
    }

    /**
     * Replace an element and return the previous value.
     */
    @Test
    void setReturnsPreviousElement() {
        SimpleList<String> collection = createSequence();

        collection.add("A");
        collection.add("B");

        String previous = collection.set(1, "X");

        assertEquals("B", previous);
        assertEquals("X", collection.get(1));
        assertEquals(2, collection.size());
    }

    /**
     * Remove the first element.
     */
    @Test
    void removeFirstReturnsElementAndUpdatesList() {
        SimpleList<String> collection = createSequence();

        collection.add("A");
        collection.add("B");
        collection.add("C");

        String removed = collection.remove(0);

        assertEquals("A", removed);
        assertEquals(2, collection.size());
        assertEquals("B", collection.get(0));
        assertEquals("C", collection.get(1));
    }

    /**
     * Remove a middle element.
     */
    @Test
    void removeMiddleReturnsValueAndClosesGap() {
        SimpleList<String> collection = createSequence();

        collection.add("A");
        collection.add("B");
        collection.add("C");

        String removed = collection.remove(1);

        assertEquals("B", removed);
        assertEquals(2, collection.size());
        assertEquals("A", collection.get(0));
        assertEquals("C", collection.get(1));
    }

    /**
     * Remove the final element.
     */
    @Test
    void removeFinalReturnsElementAndUpdatesList() {
        SimpleList<String> collection = createSequence();

        collection.add("A");
        collection.add("B");
        collection.add("C");

        String removed = collection.remove(collection.size() - 1);

        assertEquals("C", removed);
        assertEquals(2, collection.size());
        assertEquals("A", collection.get(0));
        assertEquals("B", collection.get(1));
    }

    /**
     * Search returns the first matching index.
     * Search returns -1 for a missing element.
     */
    @Test
    void indexOfReturnsFirstMatch() {
        SimpleList<String> collection = createSequence();

        collection.add("A");
        collection.add("B");
        collection.add("A");

        assertEquals(0, collection.indexOf("A"));
        assertEquals(1, collection.indexOf("B"));
        assertEquals(-1, collection.indexOf("X"));
    }

    /**
     * Null search and retrieval work correctly.
     */
    @Test
    void nullElementsAreSupported() {
        SimpleList<String> collection = createSequence();

        collection.add("A");
        collection.add(null);
        collection.add("B");

        assertTrue(collection.contains(null));
        assertEquals(1, collection.indexOf(null));
        assertNull(collection.get(1));
    }

    /**
     * Clear creates a reusable empty collection.
     */
    @Test
    void clearCreatesReusableEmptyList() {
        SimpleList<String> collection = createSequence();

        collection.add("A");
        collection.add("B");

        collection.clear();

        assertEquals(0, collection.size());
        assertTrue(collection.isEmpty());

        collection.add("C");

        assertEquals(1, collection.size());
        assertEquals("C", collection.get(0));
    }

    /**
     * Invalid indices throw the required exception.
     * Invariant validation test
     */
    @Test
    void invalidIndicesThrowException() {
        SimpleList<String> collection = createSequence();

        collection.add("A");

        assertThrows(IndexOutOfBoundsException.class, () -> collection.get(-1));

        assertThrows(IndexOutOfBoundsException.class, () -> collection.get(1));

        assertThrows(IndexOutOfBoundsException.class, () -> collection.add(2, "B"));

        assertThrows(IndexOutOfBoundsException.class, () -> collection.remove(1));
    }

    /**
     * Negative initial capacity throws IllegalArgumentException.
     * Invariant validation test..
     */
    @Test
    void negativeInitialCapacityThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new SimpleArray<>(-1));
    }

    /**
     * Growth from zero capacity
     * Array-specific test
     */
    @Test
    void growthFromZeroCapacityExpandsAndPreservesOrder() {

        SimpleArray<String> collection = new SimpleArray<>(0);

        assertEquals(0, collection.capacity());

        collection.add("A");
        assertEquals(1, collection.capacity());

        collection.add("B");
        assertEquals(2, collection.capacity());

        collection.add("C");
        assertEquals(4, collection.capacity());

        assertEquals(3, collection.size());
        assertEquals("A", collection.get(0));
        assertEquals("B", collection.get(1));
        assertEquals("C", collection.get(2));
    }

    /**
     * Append that triggers resizing
     * Order preservation after resizing
     * Multiple resizing events
     * Capacity remains at least as large as size
     * Array-specific test
     */
    @Test
    void appendTriggersResizing() {

        SimpleArray<String> collection = new SimpleArray<>(0);

        assertEquals(0, collection.capacity());
        assertTrue(collection.capacity() >= collection.size());

        collection.add("A");
        assertEquals(1, collection.capacity());
        assertTrue(collection.capacity() >= collection.size());

        collection.add("B");
        assertEquals(2, collection.capacity());
        assertTrue(collection.capacity() >= collection.size());

        collection.add("C");
        assertEquals(4, collection.capacity());
        assertTrue(collection.capacity() >= collection.size());

        collection.add("D");
        assertEquals(4, collection.capacity());
        assertTrue(collection.capacity() >= collection.size());

        assertEquals("A", collection.get(0));
        assertEquals("B", collection.get(1));
        assertEquals("C", collection.get(2));
        assertEquals("D", collection.get(3));
    }
}