package controller;

import java.util.ArrayList;
import model.LibraryItem;

public class SearchEngine {

   
    public LibraryItem linearSearch(ArrayList<LibraryItem> items, String title) {

        for (LibraryItem item : items) {

            if (item.getTitle().equalsIgnoreCase(title)) {
                return item;
            }

        }

        return null;
    }

    
    public LibraryItem binarySearch(ArrayList<LibraryItem> items, String title) {

        int left = 0;
        int right = items.size() - 1;

        while (left <= right) {

            int middle = (left + right) / 2;

            int comparison = items.get(middle).getTitle().compareToIgnoreCase(title);

            if (comparison == 0) {
                return items.get(middle);
            }

            if (comparison < 0) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }

        }

        return null;
    }

    
    public LibraryItem recursiveSearch(ArrayList<LibraryItem> items, String title, int index) {

        if (index >= items.size()) {
            return null;
        }

        if (items.get(index).getTitle().equalsIgnoreCase(title)) {
            return items.get(index);
        }

        return recursiveSearch(items, title, index + 1);
    }

    
    public void selectionSortByTitle(ArrayList<LibraryItem> items) {

        for (int i = 0; i < items.size() - 1; i++) {

            int smallest = i;

            for (int j = i + 1; j < items.size(); j++) {

                if (items.get(j).getTitle()
                        .compareToIgnoreCase(items.get(smallest).getTitle()) < 0) {

                    smallest = j;

                }

            }

            LibraryItem temp = items.get(i);
            items.set(i, items.get(smallest));
            items.set(smallest, temp);

        }

    }

   
    public void mergeSortByTitle(ArrayList<LibraryItem> items, int left, int right) {

        if (left < right) {

            int middle = (left + right) / 2;

            mergeSortByTitle(items, left, middle);

            mergeSortByTitle(items, middle + 1, right);

            merge(items, left, middle, right);

        }

    }

    private void merge(ArrayList<LibraryItem> items, int left, int middle, int right) {

        ArrayList<LibraryItem> temp = new ArrayList<>();

        int i = left;
        int j = middle + 1;

        while (i <= middle && j <= right) {

            if (items.get(i).getTitle()
                    .compareToIgnoreCase(items.get(j).getTitle()) <= 0) {

                temp.add(items.get(i));
                i++;

            } else {

                temp.add(items.get(j));
                j++;

            }

        }

        while (i <= middle) {

            temp.add(items.get(i));
            i++;

        }

        while (j <= right) {

            temp.add(items.get(j));
            j++;

        }

        for (int k = 0; k < temp.size(); k++) {

            items.set(left + k, temp.get(k));

        }

    }

    
    public void quickSortByTitle(ArrayList<LibraryItem> items, int low, int high) {

        if (low < high) {

            int pivotIndex = partition(items, low, high);

            quickSortByTitle(items, low, pivotIndex - 1);

            quickSortByTitle(items, pivotIndex + 1, high);

        }

    }

    private int partition(ArrayList<LibraryItem> items, int low, int high) {

        LibraryItem pivot = items.get(high);

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (items.get(j).getTitle()
                    .compareToIgnoreCase(pivot.getTitle()) <= 0) {

                i++;

                LibraryItem temp = items.get(i);
                items.set(i, items.get(j));
                items.set(j, temp);

            }

        }

        LibraryItem temp = items.get(i + 1);
        items.set(i + 1, items.get(high));
        items.set(high, temp);

        return i + 1;
    }

}