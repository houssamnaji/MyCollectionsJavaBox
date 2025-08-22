package com.mycollections.impl;

import com.mycollections.core.MySet;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.StringJoiner;

/**
 * Ensemble basé sur MyHashTable (clé = élément, valeur = PRESENT).
 * @param <E> type des éléments
 */
public class MyHashSet<E> implements MySet<E> {

    private static final Object PRESENT = new Object();
    private final MyHashTable<E, Object> table = new MyHashTable<>();

    @Override
    public boolean add(E element) {
        Object old = table.put(element, PRESENT);
        return old == null;
    }

    @Override
    public boolean contains(E element) { return table.containsKey(element); }

    @Override
    public boolean remove(E element) { return table.remove(element) != null; }

    @Override
    public int size() { return table.size(); }

    @Override
    public boolean isEmpty() { return table.isEmpty(); }

    @Override
    public Iterator<E> iterator() {
        Iterator<com.mycollections.core.MyMap.Entry<E,Object>> it = table.iterator();
        return new Iterator<E>() {
            @Override public boolean hasNext() { return it.hasNext(); }
            @Override public E next() { return it.next().getKey(); }
        };
    }

    @Override
    public String toString() {
        StringJoiner sj = new StringJoiner(", ", "{", "}");
        for (E e : this) sj.add(String.valueOf(e));
        return sj.toString();
    }
}
