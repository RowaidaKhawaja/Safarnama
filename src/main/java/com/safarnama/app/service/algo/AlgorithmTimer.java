package com.safarnama.app.service.algo;

import java.util.*;

public class AlgorithmTimer {

    public static <T> long timeBubble(List<T> list, Comparator<T> c) {
        List<T> copy = new ArrayList<>(list);
        long start = System.nanoTime();
        SortingAlgorithms.bubbleSort(copy, c);
        return System.nanoTime() - start;
    }

    public static <T> long timeMerge(List<T> list, Comparator<T> c) {
        List<T> copy = new ArrayList<>(list);
        long start = System.nanoTime();
        SortingAlgorithms.mergeSort(copy, c);
        return System.nanoTime() - start;
    }

    public static <T> long timeQuick(List<T> list, Comparator<T> c) {
        List<T> copy = new ArrayList<>(list);
        long start = System.nanoTime();
        SortingAlgorithms.quickSort(copy, c);
        return System.nanoTime() - start;
    }
}