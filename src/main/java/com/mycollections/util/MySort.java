package com.mycollections.util;

import java.util.*;

/**
 * Implémentations pédagogiques de tris classiques.
 * - Insertion sort (O(n^2))
 * - Merge sort (O(n log n), stable)
 * - Quick sort (O(n log n) en moyenne)
 * - Radix sort (entiers, O(n·k))
 */
public class MySort {

    // -------------------------
    // Insertion Sort (O(n^2))
    // -------------------------
    public static <E extends Comparable<? super E>> void insertionSort(List<E> list) {
        for (int i = 1; i < list.size(); i++) {
            E key = list.get(i);
            int j = i - 1;
            while (j >= 0 && list.get(j).compareTo(key) > 0) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    public static <E> void insertionSort(List<E> list, Comparator<? super E> comparator) {
        for (int i = 1; i < list.size(); i++) {
            E key = list.get(i);
            int j = i - 1;
            while (j >= 0 && comparator.compare(list.get(j), key) > 0) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    // -------------------------
    // Merge Sort (O(n log n))
    // -------------------------
    public static <E extends Comparable<? super E>> void mergeSort(List<E> list) {
        if (list.size() <= 1) return;
        int mid = list.size() / 2;
        List<E> left = new ArrayList<>(list.subList(0, mid));
        List<E> right = new ArrayList<>(list.subList(mid, list.size()));
        mergeSort(left);
        mergeSort(right);
        merge(list, left, right);
    }

    private static <E extends Comparable<? super E>> void merge(List<E> list, List<E> left, List<E> right) {
        int i = 0, j = 0, k = 0;
        while (i < left.size() && j < right.size()) {
            if (left.get(i).compareTo(right.get(j)) <= 0) list.set(k++, left.get(i++));
            else list.set(k++, right.get(j++));
        }
        while (i < left.size()) list.set(k++, left.get(i++));
        while (j < right.size()) list.set(k++, right.get(j++));
    }

    public static <E> void mergeSort(List<E> list, Comparator<? super E> comparator) {
        if (list.size() <= 1) return;
        int mid = list.size() / 2;
        List<E> left = new ArrayList<>(list.subList(0, mid));
        List<E> right = new ArrayList<>(list.subList(mid, list.size()));
        mergeSort(left, comparator);
        mergeSort(right, comparator);
        merge(list, left, right, comparator);
    }

    private static <E> void merge(List<E> list, List<E> left, List<E> right, Comparator<? super E> comparator) {
        int i = 0, j = 0, k = 0;
        while (i < left.size() && j < right.size()) {
            if (comparator.compare(left.get(i), right.get(j)) <= 0) list.set(k++, left.get(i++));
            else list.set(k++, right.get(j++));
        }
        while (i < left.size()) list.set(k++, left.get(i++));
        while (j < right.size()) list.set(k++, right.get(j++));
    }

    // -------------------------
    // Quick Sort (O(n log n) en pratique)
    // -------------------------
    public static <E extends Comparable<? super E>> void quickSort(List<E> list) {
        if (list.size() <= 1) return;
        quickSort(list, 0, list.size() - 1);
    }

    private static <E extends Comparable<? super E>> void quickSort(List<E> list, int low, int high) {
        if (low < high) {
            int pi = partition(list, low, high);
            quickSort(list, low, pi - 1);
            quickSort(list, pi + 1, high);
        }
    }

    private static <E extends Comparable<? super E>> int partition(List<E> list, int low, int high) {
        E pivot = list.get(high);
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (list.get(j).compareTo(pivot) <= 0) {
                i++;
                Collections.swap(list, i, j);
            }
        }
        Collections.swap(list, i + 1, high);
        return i + 1;
    }

    public static <E> void quickSort(List<E> list, Comparator<? super E> comparator) {
        if (list.size() <= 1) return;
        quickSort(list, 0, list.size() - 1, comparator);
    }

    private static <E> void quickSort(List<E> list, int low, int high, Comparator<? super E> comparator) {
        if (low < high) {
            int pi = partition(list, low, high, comparator);
            quickSort(list, low, pi - 1, comparator);
            quickSort(list, pi + 1, high, comparator);
        }
    }

    private static <E> int partition(List<E> list, int low, int high, Comparator<? super E> comparator) {
        E pivot = list.get(high);
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (comparator.compare(list.get(j), pivot) <= 0) {
                i++;
                Collections.swap(list, i, j);
            }
        }
        Collections.swap(list, i + 1, high);
        return i + 1;
    }

    // -------------------------
    // Radix Sort (O(n*k))
    // -------------------------
    public static void radixSort(int[] arr) {
        int max = Arrays.stream(arr).max().orElse(0);
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortByDigit(arr, exp);
        }
    }

    private static void countingSortByDigit(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++) {
            int digit = (arr[i] / exp) % 10;
            count[digit]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        System.arraycopy(output, 0, arr, 0, n);
    }

    // Overload pour List<Integer>
    public static void radixSort(List<Integer> list) {
        int[] arr = list.stream().mapToInt(Integer::intValue).toArray();
        radixSort(arr);
        for (int i = 0; i < arr.length; i++) list.set(i, arr[i]);
    }
}
