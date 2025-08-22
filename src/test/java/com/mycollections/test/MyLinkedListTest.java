package com.mycollections.test;

import com.mycollections.impl.MyLinkedList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyLinkedListTest {

    @Test
    void basics() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.add("X"); list.add("Y"); list.add("Z");
        assertEquals(3, list.size());
        assertEquals("Y", list.get(1));
        assertEquals("Y", list.remove(1));
        assertEquals("[X -> Z]", list.toString());
    }
}
