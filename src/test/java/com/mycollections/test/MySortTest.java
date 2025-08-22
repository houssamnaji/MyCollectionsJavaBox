package com.mycollections.test;

import com.mycollections.util.MySort;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class MySortTest {

    @Test
    void mergeQuickInsertion() {
        List<Integer> data = new ArrayList<>(Arrays.asList(5,1,4,2,3));
        MySort.mergeSort(data);
        assertEquals(Arrays.asList(1,2,3,4,5), data);

        data = new ArrayList<>(Arrays.asList(3,2,1));
        MySort.quickSort(data);
        assertEquals(Arrays.asList(1,2,3), data);

        List<String> words = new ArrayList<>(Arrays.asList("bbb","a","cc"));
        MySort.insertionSort(words, Comparator.comparingInt(String::length));
        assertEquals(Arrays.asList("a","cc","bbb"), words);
    }

    @Test
    void radix() {
        int[] arr = {170, 45, 75, 90, 802, 24, 2, 66};
        MySort.radixSort(arr);
        assertArrayEqual(new int[]{2,24,45,66,75,90,170,802}, arr);
    }

    // Petit helper pour éviter d'importer d'autres libs
    private static void assertArrayEqual(int[] expected, int[] actual) {
        assertEquals(expected.length, actual.length);
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], actual[i]);
        }
    }
}
