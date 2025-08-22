package com.mycollections.core;

import java.util.Iterator;

/**
 * Interface minimale d'une table de hachage (clé → valeur).
 * @param <K> type de clé
 * @param <V> type de valeur
 */
public interface MyMap<K, V> extends Iterable<MyMap.Entry<K, V>> {

    /**
     * Paire (clé, valeur) de la map.
     */
    interface Entry<K, V> {
        K getKey();
        V getValue();
        V setValue(V newValue);
    }

    V put(K key, V value);
    V get(K key);
    V remove(K key);
    boolean containsKey(K key);
    int size();
    boolean isEmpty();

    @Override
    Iterator<Entry<K, V>> iterator();
}
