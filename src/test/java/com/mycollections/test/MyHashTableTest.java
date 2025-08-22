package com.mycollections.test;

import com.mycollections.impl.MyHashTable;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyHashTableTest {

    @Test
    void putGetRemove() {
        MyHashTable<String, Integer> map = new MyHashTable<>();
        assertNull(map.put("a", 1));
        assertEquals(1, map.put("a", 2)); // replace
        assertEquals(2, map.get("a"));
        assertTrue(map.containsKey("a"));
        assertEquals(2, map.remove("a"));
        assertFalse(map.containsKey("a"));
    }
}
