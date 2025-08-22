package com.mycollections.impl;

import com.mycollections.core.MyList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.StringJoiner;

/**
 * Liste chaînée simple.
 * @param <E> type des éléments
 */
public class MyLinkedList<E> implements MyList<E> {

    private static class Node<E> {
        E data;
        Node<E> next;
        Node(E d) { this.data = d; }
    }

    private Node<E> head;
    private Node<E> tail;
    private int size;

    @Override
    public void add(E element) {
        Node<E> n = new Node<>(element);
        if (head == null) {
            head = tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
        size++;
    }

    @Override
    public E get(int index) {
        checkIndex(index);
        Node<E> c = head;
        for (int i = 0; i < index; i++) c = c.next;
        return c.data;
    }

    @Override
    public E remove(int index) {
        checkIndex(index);
        if (index == 0) {
            E val = head.data;
            head = head.next;
            if (head == null) tail = null;
            size--;
            return val;
        }
        Node<E> prev = head;
        for (int i = 0; i < index - 1; i++) prev = prev.next;
        Node<E> target = prev.next;
        prev.next = target.next;
        if (target == tail) tail = prev;
        size--;
        return target.data;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
    }

    @Override
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            Node<E> cur = head;
            @Override
            public boolean hasNext() { return cur != null; }

            @Override
            public E next() {
                if (cur == null) throw new NoSuchElementException();
                E val = cur.data;
                cur = cur.next;
                return val;
            }
        };
    }

    @Override
    public String toString() {
        StringJoiner sj = new StringJoiner(" -> ", "[", "]");
        Node<E> c = head;
        while (c != null) {
            sj.add(String.valueOf(c.data));
            c = c.next;
        }
        return sj.toString();
    }
}
