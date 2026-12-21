/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Progressive Software Development Project: Legal Records Manager
 *
 * @author Oscar Anaya
 *
 *Doubly-Linked Deque Implementation
 *
 * @param <E>
 *
 * Doubly linked invariants *
 * Empty deque: head and tail are null.
 * Nonempty deque: head and tail are non-null.
 * One-element deque: head and tail reference the same node.
 * head.previous == null.
 * tail.next == null.
 * Forward traversal from head reaches tail.
 * Backward traversal from tail reaches head.
 * Each adjacent pair has consistent next and previous references.
 * The number of reachable nodes equals size.
 * No unintended cycle exists. *
 */
package edu.nova.csc223.collection;

import java.util.NoSuchElementException;
import java.io.Serializable;

public class DoublyLinkedDeque<E> implements SimpleDeque<E>, Serializable {

    /**
     * Represents a single node in a double-linked deque, storing a single element and references for the adjacent nodes
     * @param <E> element to be stored in the node
     */
    private static class Node<E> implements Serializable{

    private E element;
    private Node<E> previous;
    private Node<E> next;

        /**
         * constructor for the Node class.
         * @param element
         * @param previous
         * @param next
         */
    private Node(E element, Node<E> previous, Node<E> next){
        this.element = element;
        this.previous = previous;
        this.next = next;
    }
}

    /**
     * Global variables for the DoublyLinkedDeque
     */
    private Node<E> head;
    private Node<E> tail;
    private int size;

    /**
     * Constructor for DoublyLinkedDeque. Starts a Deque with size 0 and null references for head and tail
     */
    public DoublyLinkedDeque() {
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Returns size of list
     * @return size int
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Returns True if list is empty; false if not empty
     * @return
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Adds new element at the head of the Deque
     * @param element
     */
    @Override
    public void addFirst(E element) {

        Node<E> newNode = new Node<>(element, null, null);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.previous = newNode;
            head = newNode;
        }

        size++;
    }

    /**
     * Adds new element at the tail of the Deque
     * @param element
     */
    @Override
    public void addLast(E element) {

        Node<E> newNode = new Node<>(element, null, null);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.previous = tail;
            tail.next = newNode;
            tail = newNode;
        }

        size++;
    }

    /**
     * Removes element from the head of the Deque. Returns removed element.
     * @return
     */
    @Override
    public E removeFirst(){
        ensureNotEmpty();

        Node<E> removedNode = head;
        E removed = removedNode.element;

        head = head.next;
        removedNode.next = null;
        size--;

        if (size == 0) {
            tail = null;
        }else {
            head.previous = null;
        }

        return removed;
    }

    /**
     * Removes element from the tail of the Deque. Returns removed element
     * @return
     */
    @Override
    public E removeLast(){
        ensureNotEmpty();

        Node<E> removedNode = tail;
        E removed = removedNode.element;

        tail = tail.previous;
        removedNode.previous = null;
        size--;

        if (size == 0) {
            head = null;
        }else {
            tail.next = null;
        }

        return removed;
    }

    /**
     * Returns element at the head of the Deque. No structural changes
     * @return
     */
    @Override
    public E peekFirst() {
        ensureNotEmpty();
        return head.element;
    }

    /**
     * Returns element at the tail of the Deque. No structural changes
     * @return
     */
    @Override
    public E peekLast(){
        ensureNotEmpty();
        return tail.element;
    }

    /**
     * Nullifies all elements and converts size of list to 0
     */
    @Override
    public void clear(){
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Helper method to verify invariant: Queue cannot be empty before accessing or removing an element
     */
    private void ensureNotEmpty() {
        if (isEmpty()) {
            throw new NoSuchElementException("The deque is empty.");
        }
    }
}
