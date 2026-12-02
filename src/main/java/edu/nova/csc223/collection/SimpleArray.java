/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Programming Challenge Module 3 - Sequential Collection Implementation and Analysis
 *
 * @author Oscar Anaya
 */
package edu.nova.csc223.collection;

public class SimpleArray<E> implements SimpleList<E>{
    private Object[] elements;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;

    /**
     * Default-capacity Constructor
     */
    public SimpleArray() {
        this(DEFAULT_CAPACITY);

    }

    /**
     * Explicit-capacity Constructor
     * @param initialCapacity
     */
    public SimpleArray(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException(
                    "Initial capacity cannot be negative.");
        }

        elements = new Object[initialCapacity];
        size = 0;
    }

    /**
     * Returns the number of logical elements.
     * @return int
     */
    @Override
    public int size(){
        return size;
    }

    /**
     * Return true exactly when size is zero.
     * @return boolean
     */
    @Override
    public boolean isEmpty(){
        return size == 0;
    }

    /**
     * Return the element at an existing index.
     * @param index
     * @return element
     */
    @Override
    public E get(int index){
        checkElementIndex(index);
        return elementAt(index);
    }

    /**
     * Replace an existing element and return the prior value.
     * @param index
     * @param element (new element)
     * @return element (previous element)
     */
    @Override
    public E set(int index, E element) {
        checkElementIndex(index);

        E previous = elementAt(index);
        elements[index] = element;

        return previous;
    }

    /**
     * Append the element to the end.
     * @param element
     */
    @Override
    public void add(E element) {
        ensureCapacityForOneMore();

        elements[size] = element;
        size++;
    }

    /**
     * Insert at a valid position while preserving existing order.
     * @param index
     * @param element
     */
    @Override
    public void add(int index, E element) {

        checkInsertionIndex(index);
        ensureCapacityForOneMore();

        for (int i = size; i > index; i--) {
            elements[i] = elements[i - 1];
        }

        elements[index] = element;
        size++;
    }

    /**
     * Remove and return the element at an existing index.
     * @param index
     * @return
     */
    @Override
    public E remove(int index) {
        checkElementIndex(index);

        E removed = elementAt(index);

        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }

        size--;
        elements[size] = null;

        return removed;
    }

    /**
     * Return the first matching index or -1 when absent.
     * @param element
     * @return int
     */
    @Override
    public int indexOf(E element) {
        for (int i = 0; i < size; i++) {
            if (elementsEqual(elementAt(i), element)) {
                return i;
            }
        }

        return -1;
    }

    /**
     * Return whether a matching element is present.
     * @param element
     * @return boolean
     */
    @Override
    public boolean contains(E element) {
        return indexOf(element) >= 0;
    }

    /**
     * Remove all logical elements and leave a reusable empty SimpleArray.
     */
    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            elements[i] = null;
        }

        size = 0;
    }

    /**
     * Diagnostic method - Returns capacity size
     * @return int
     */
    public int capacity() {
        return elements.length;
    }

    /**
     * Helper Methods - Invariant validation
     * @param index
     */
    private void checkElementIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    "Index: " + index
                            + ", size: " + size);
        }
    }
    private void checkInsertionIndex(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException(
                    "Insertion index: " + index
                            + ", size: " + size);
        }
    }

    /**
     * Helper method - Returns element currently stored at specified index
     * @param index
     * @return element
     */
    private E elementAt(int index) {
        return (E) elements[index];
    }

    /**
     * Helper method - Compares 2 elements. Returns boolean value.
     * @param first element
     * @param second element
     * @return boolean
     */
    private boolean elementsEqual(E first, E second) {

        if (first == null) {
            return second == null;
        }

        return first.equals(second);
    }

    /**
     * Helper method - Doubles capacity if array is full. Increases capacity to 1 if current capacity is 0.
     */
    private void ensureCapacityForOneMore() {

        if (size < elements.length) {
            return;
        }

        int newCapacity = elements.length == 0 ? 1: elements.length * 2;

        Object[] larger = new Object[newCapacity];

        for (int i = 0; i < size; i++) {
            larger[i] = elements[i];
        }

        elements = larger;
    }
}
