package com.mycollections.impl;

import com.mycollections.core.MyMap;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.StringJoiner;

/**
 * Table de hachage avec chaînage séparé.
 * @param <K> type clé
 * @param <V> type valeur
 */
public class MyHashTable<K, V> implements MyMap<K, V> {

    private static class Node<K, V> implements Entry<K, V> {
        final K key;
        V value;
        Node<K, V> next;
        Node(K k, V v, Node<K,V> n) { key = k; value = v; next = n; }

        @Override public K getKey() { return key; }
        @Override public V getValue() { return value; }
        @Override public V setValue(V newValue) { V old = value; value = newValue; return old; }
    }

    @SuppressWarnings("unchecked")
    private Node<K,V>[] newTable(int capacity) {
        return (Node<K,V>[]) new Node[capacity];
    }

    private Node<K, V>[] table;
    private int size;
    private int threshold;
    private final float loadFactor = 0.75f;

    public MyHashTable() {
        table = newTable(16);
        threshold = (int) (table.length * loadFactor);
    }

    private int index(Object key) {
        int h = (key == null) ? 0 : key.hashCode();
        // spread bits (simple)
        h ^= (h >>> 16);
        return (h & 0x7fffffff) % table.length;
    }

    @Override
    public V put(K key, V value) {
        int idx = index(key);
        for (Node<K,V> n = table[idx]; n != null; n = n.next) {
            if ((key == null && n.key == null) || (key != null && key.equals(n.key))) {
                return n.setValue(value);
            }
        }
        table[idx] = new Node<>(key, value, table[idx]);
        size++;
        if (size > threshold) resize();
        return null;
    }

    @Override
    public V get(K key) {
        int idx = index(key);
        for (Node<K,V> n = table[idx]; n != null; n = n.next) {
            if ((key == null && n.key == null) || (key != null && key.equals(n.key))) {
                return n.value;
            }
        }
        return null;
    }

    @Override
    public V remove(K key) {
        int idx = index(key);
        Node<K,V> prev = null;
        Node<K,V> cur = table[idx];
        while (cur != null) {
            if ((key == null && cur.key == null) || (key != null && key.equals(cur.key))) {
                if (prev == null) table[idx] = cur.next;
                else prev.next = cur.next;
                size--;
                return cur.value;
            }
            prev = cur;
            cur = cur.next;
        }
        return null;
    }

    @Override
    public boolean containsKey(K key) { return get(key) != null; }

    @Override
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @SuppressWarnings("unchecked")
    private void resize() {
        Node<K,V>[] old = table;
        table = newTable(old.length * 2);
        threshold = (int) (table.length * loadFactor);
        for (Node<K,V> head : old) {
            while (head != null) {
                Node<K,V> next = head.next;
                int idx = index(head.key);
                head.next = table[idx];
                table[idx] = head;
                head = next;
            }
        }
    }

    @Override
    public Iterator<Entry<K, V>> iterator() {
        return new Iterator<Entry<K,V>>() {
            int bucket = 0;
            Node<K,V> cur = advance();
            private Node<K,V> advance() {
                while (bucket < table.length) {
                    if (table[bucket] != null) return table[bucket];
                    bucket++;
                }
                return null;
            }
            @Override
            public boolean hasNext() { return cur != null; }

            @Override
            public Entry<K, V> next() {
                if (cur == null) throw new NoSuchElementException();
                Node<K,V> res = cur;
                if (cur.next != null) cur = cur.next;
                else { bucket++; cur = advance(); }
                return res;
            }
        };
    }

    @Override
    public String toString() {
        StringJoiner sj = new StringJoiner(", ", "{", "}");
        for (Entry<K,V> e : this) {
            sj.add(String.valueOf(e.getKey()) + "=" + String.valueOf(e.getValue()));
        }
        return sj.toString();
    }
}
