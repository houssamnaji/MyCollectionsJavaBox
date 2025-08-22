package com.mycollections.impl;

import com.mycollections.core.MySet;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;
import java.util.StringJoiner;

/**
 * Ensemble ordonné via un arbre binaire de recherche (non équilibré).
 * @param <E> éléments comparables (ordre naturel)
 */
public class MyTreeSet<E extends Comparable<? super E>> implements MySet<E> {

    private static class Node<E> {
        E key;
        Node<E> left, right;
        Node(E k) { key = k; }
    }

    private Node<E> root;
    private int size;

    @Override
    public boolean add(E element) {
        if (root == null) { root = new Node<>(element); size++; return true; }
        Node<E> cur = root, parent = null;
        int cmp = 0;
        while (cur != null) {
            cmp = element.compareTo(cur.key);
            if (cmp == 0) return false;
            parent = cur;
            cur = (cmp < 0) ? cur.left : cur.right;
        }
        if (cmp < 0) parent.left = new Node<>(element); else parent.right = new Node<>(element);
        size++;
        return true;
    }

    @Override
    public boolean contains(E element) {
        Node<E> cur = root;
        while (cur != null) {
            int cmp = element.compareTo(cur.key);
            if (cmp == 0) return true;
            cur = (cmp < 0) ? cur.left : cur.right;
        }
        return false;
    }

    @Override
    public boolean remove(E element) {
        Node<E> cur = root, parent = null;
        while (cur != null) {
            int cmp = element.compareTo(cur.key);
            if (cmp == 0) break;
            parent = cur;
            cur = (cmp < 0) ? cur.left : cur.right;
        }
        if (cur == null) return false;

        // cas 1: 0 ou 1 enfant
        if (cur.left == null || cur.right == null) {
            Node<E> child = (cur.left != null) ? cur.left : cur.right;
            if (parent == null) root = child;
            else if (parent.left == cur) parent.left = child;
            else parent.right = child;
        } else {
            // cas 2: deux enfants -> successeur (min dans le sous-arbre droit)
            Node<E> succParent = cur;
            Node<E> succ = cur.right;
            while (succ.left != null) { succParent = succ; succ = succ.left; }
            cur.key = succ.key;
            if (succParent.left == succ) succParent.left = succ.right;
            else succParent.right = succ.right;
        }
        size--;
        return true;
    }

    @Override
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            Stack<Node<E>> st = init();
            private Stack<Node<E>> init() {
                Stack<Node<E>> s = new Stack<>();
                pushLeft(root, s);
                return s;
            }
            private void pushLeft(Node<E> n, Stack<Node<E>> s) {
                while (n != null) { s.push(n); n = n.left; }
            }
            @Override public boolean hasNext() { return !st.isEmpty(); }
            @Override public E next() {
                if (st.isEmpty()) throw new NoSuchElementException();
                Node<E> n = st.pop();
                if (n.right != null) pushLeft(n.right, st);
                return n.key;
            }
        };
    }

    @Override
    public String toString() {
        StringJoiner sj = new StringJoiner(", ", "{", "}");
        for (E e : this) sj.add(String.valueOf(e));
        return sj.toString();
    }
}
