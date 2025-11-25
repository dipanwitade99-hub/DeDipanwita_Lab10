package sortedList;

import java.util.ArrayList;

public class SortedList {

    private final ArrayList<String> data = new ArrayList<>();

    // Add element in sorted order using manual binary search
    public void add(String value) {
        int index = findInsertPosition(value);
        data.add(index, value);
    }

    // Manual binary search to find index of element OR insertion point
    // If found → returns the index
    // If NOT found → returns the index where it SHOULD be inserted
    public int findInsertPosition(String value) {
        int low = 0;
        int high = data.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            String midVal = data.get(mid);
            int cmp = value.compareTo(midVal);

            if (cmp == 0) {
                return mid; // FOUND
            } else if (cmp < 0) {
                high = mid - 1; // go left
            } else {
                low = mid + 1; // go right
            }
        }
        return low; // insertion point
    }

    public boolean contains(String value) {
        int index = findInsertPosition(value);
        return index < data.size() && data.get(index).equals(value);
    }

    public ArrayList<String> getData() {
        return data;
    }

    @Override
    public String toString() {
        return data.toString();
    }
}