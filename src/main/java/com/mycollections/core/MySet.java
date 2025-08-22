package com.mycollections.core;

import java.util.Iterator;

/**
 * Interface minimale d'un ensemble (valeurs uniques).
 * @param <E> le type des éléments
 */
public interface MySet<E> extends Iterable<E> {
    boolean add(E element);
    boolean contains(E element);
    boolean remove(E element);
    int size();
    boolean isEmpty();

    @Override
    Iterator<E> iterator();
}
