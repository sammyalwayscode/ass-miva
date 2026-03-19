package controller;

import model.*;
import java.util.*;

public class SearchEngine {

    // Linear Search
    public static LibraryItem linearSearch(List<LibraryItem> items, String title) {
        for (LibraryItem item : items) {
            if (item.getTitle().equalsIgnoreCase(title)) {
                return item;
            }
        }
        return null;
    }

    // Recursive Search
    public static LibraryItem recursiveSearch(List<LibraryItem> items, String title, int index) {
        if (index >= items.size()) return null;

        if (items.get(index).getTitle().equalsIgnoreCase(title)) {
            return items.get(index);
        }

        return recursiveSearch(items, title, index + 1);
    }

    // Insertion Sort
    public static void insertionSort(List<LibraryItem> items) {
        for (int i = 1; i < items.size(); i++) {
            LibraryItem key = items.get(i);
            int j = i - 1;

            while (j >= 0 && items.get(j).getTitle().compareTo(key.getTitle()) > 0) {
                items.set(j + 1, items.get(j));
                j--;
            }
            items.set(j + 1, key);
        }
    }


}