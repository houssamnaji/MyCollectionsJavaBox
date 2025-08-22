package com.mycollections.test;

import com.mycollections.impl.MyArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyArrayListTest {

    @Test
    void testAddGetRemove() {
        MyArrayList<Integer> list = new MyArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(3, list.size());
        assertEquals(20, list.get(1));
        assertEquals(20, list.remove(1));
        assertEquals(2, list.size());
    }

    @Test
    void testToString() {
        MyArrayList<String> list = new MyArrayList<>();
        list.add("A"); list.add("B");
        assertEquals("[A, B]", list.toString());
    }
}
