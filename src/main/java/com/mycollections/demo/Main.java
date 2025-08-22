package com.mycollections.demo;

import com.mycollections.impl.*;
import com.mycollections.util.MySort;
import com.mycollections.string.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Listes
        MyArrayList<String> arr = new MyArrayList<>();
        arr.add("Zara"); arr.add("Ali"); arr.add("Omar");
        System.out.println("MyArrayList      : " + arr);

        MyLinkedList<Integer> ll = new MyLinkedList<>();
        ll.add(3); ll.add(1); ll.add(2);
        System.out.println("MyLinkedList     : " + ll);

        // Set & Map
        MyHashSet<String> set = new MyHashSet<>();
        set.add("A"); set.add("B"); set.add("A");
        System.out.println("MyHashSet        : " + set);

        MyTreeSet<Integer> ts = new MyTreeSet<>();
        ts.add(5); ts.add(1); ts.add(3); ts.add(2);
        System.out.println("MyTreeSet        : " + ts);

        MyHashTable<String, Integer> map = new MyHashTable<>();
        map.put("x", 1); map.put("y", 2); map.put("x", 9);
        System.out.println("MyHashTable      : " + map);

        // MyString vs MyStringBuilder
        MyString hello = new MyString("Hello ".toCharArray());
        MyString world = new MyString("World".toCharArray());
        System.out.println("MyString         : " + hello.concat(world));

        MyStringBuilder sb = new MyStringBuilder();
        sb.append("Score=").append(42).append('!');
        System.out.println("MyStringBuilder  : " + sb);

        // Sorts
        List<Integer> numbers = new ArrayList<>(Arrays.asList(5, 2, 9, 1, 3));
        MySort.mergeSort(numbers);
        System.out.println("MergeSort        : " + numbers);

        List<String> words = new ArrayList<>(Arrays.asList("bbb", "a", "cc"));
        MySort.insertionSort(words, Comparator.comparingInt(String::length));
        System.out.println("Insertion+Comp   : " + words);

        int[] arr2 = {170, 45, 75, 90, 802, 24, 2, 66};
        MySort.radixSort(arr2);
        System.out.println("RadixSort        : " + Arrays.toString(arr2));
    }
}
