package com.mycollections.test;

import com.mycollections.impl.MyHashSet;
import com.mycollections.impl.MyTreeSet;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MySetTest {

    @Test
    void hashSetBasics() {
        MyHashSet<String> set = new MyHashSet<>();
        assertTrue(set.add("A"));
        assertFalse(set.add("A"));
        assertTrue(set.contains("A"));
        assertTrue(set.remove("A"));
        assertFalse(set.contains("A"));
    }

    @Test
    void treeSetOrder() {
        MyTreeSet<Integer> ts = new MyTreeSet<>();
        ts.add(5); ts.add(1); ts.add(3); ts.add(2);
        // itère par ordre croissant
        StringBuilder sb = new StringBuilder();
        for (int x : ts) sb.append(x);
        assertEquals("1235", sb.toString());
    }
}
