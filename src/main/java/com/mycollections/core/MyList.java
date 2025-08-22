package com.mycollections.core;

import java.util.Iterator;

/**
 * Interface générique représentant une liste simple.
 * @param <E> le type des éléments de la liste
 */
public interface MyList<E> extends Iterable<E> {
    void add(E element);
    E get(int index);
    E remove(int index);
    int size();
    boolean isEmpty();

    @Override
    Iterator<E> iterator();
}
