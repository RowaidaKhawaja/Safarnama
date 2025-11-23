package com.safarnama.app.service.algo;

import java.util.*;

public class SearchingAlgorithms {

    public static <T extends Comparable<T>> int linearSearch(List<T> list, T key) {
        for (int i = 0; i < list.size(); i++)
            if (list.get(i).compareTo(key) == 0) return i;
        return -1;
    }

    public static <T> int binarySearch(List<T> list, T key, Comparator<T> c) {
        int low = 0, high = list.size() - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            int cmp = c.compare(list.get(mid), key);
            if (cmp < 0) low = mid + 1;
            else if (cmp > 0) high = mid - 1;
            else return mid;
        }
        return -1;
    }
}