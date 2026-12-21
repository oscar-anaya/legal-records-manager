/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * @author Oscar Anaya
 *  Deque Interface
 *
 * @param <E>
 *
 *  Logical Invariants:
 *  Size is nonnegative.
 *  Size equals the number of logical elements.
 *  If size is zero, no front or rear element is accessible.
 *  If size is one, the same element is both front and rear.
 *  Insertion at one end does not disturb the relative order of existing elements.
 *  Removal deletes exactly one selected end element.
 *  Peek operations do not modify state.
 */
package edu.nova.csc223.collection;

public interface SimpleDeque<E> {

    int size();

    boolean isEmpty();

    void addFirst(E element);

    void addLast(E element);

    E removeFirst();

    E removeLast();

    E peekFirst();

    E peekLast();

    void clear();
}