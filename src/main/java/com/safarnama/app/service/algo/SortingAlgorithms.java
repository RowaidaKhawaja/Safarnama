package com.safarnama.app.service.algo;

import java.util.*;

public class SortingAlgorithms {

    public static <T> void bubbleSort(List<T> list, Comparator<T> c) {
        int n = list.size();
        boolean swapped;
        do {
            swapped = false;
            for (int i = 1; i < n; i++) {
                if (c.compare(list.get(i - 1), list.get(i)) > 0) {
                    Collections.swap(list, i - 1, i);
                    swapped = true;
                }
            }
            n--;
        } while (swapped);
    }

    public static <T> void mergeSort(List<T> list, Comparator<T> c) {
        if (list.size() < 2) return;
        int mid = list.size() / 2;
        List<T> left = new ArrayList<>(list.subList(0, mid));
        List<T> right = new ArrayList<>(list.subList(mid, list.size()));
        mergeSort(left, c);
        mergeSort(right, c);
        merge(left, right, list, c);
    }

    private static <T> void merge(List<T> left, List<T> right, List<T> dest, Comparator<T> c) {
        int i = 0, j = 0, k = 0;
        while (i < left.size() && j < right.size()) {
            if (c.compare(left.get(i), right.get(j)) <= 0) dest.set(k++, left.get(i++));
            else dest.set(k++, right.get(j++));
        }
        while (i < left.size()) dest.set(k++, left.get(i++));
        while (j < right.size()) dest.set(k++, right.get(j++));
    }

    public static <T> void quickSort(List<T> list, Comparator<T> c) {
        quickSort(list, 0, list.size() - 1, c);
    }

    private static <T> void quickSort(List<T> list, int low, int high, Comparator<T> c) {
        if (low < high) {
            int pi = partition(list, low, high, c);
            quickSort(list, low, pi - 1, c);
            quickSort(list, pi + 1, high, c);
        }
    }

    private static <T> int partition(List<T> list, int low, int high, Comparator<T> c) {
        T pivot = list.get(high);
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (c.compare(list.get(j), pivot) <= 0) {
                i++;
                Collections.swap(list, i, j);
            }
        }
        Collections.swap(list, i + 1, high);
        return i + 1;
    }
}