/**
 * CSC 223 - Data Structures and Algorithms
 * Professor Emilia Butu
 * Programming Challenge Module 3 - Sequential Collection Implementation and Analysis
 *
 * @author Oscar Anaya
 */
package edu.nova.csc223.collection;


public interface SimpleList<E> {

    int size();
    //Return the number of logical elements.

    boolean isEmpty();
    //Return true exactly when size is zero.

    E get(int index);
    //Return the element at an existing index.

    E set(int index, E element);
    //Replace an existing element and return the prior value.

    void add(E element);
    //Append the element to the end.

    void add(int index, E element);
    //Insert at a valid position while preserving existing order.

    E remove(int index);
    //Remove and return the element at an existing index.

    int indexOf(E element);
    //Return the first matching index or -1 when absent.

    boolean contains(E element);
    //Return whether a matching element is present.

    void clear();
    //Remove all logical elements and leave a reusable empty ArrayList.
}