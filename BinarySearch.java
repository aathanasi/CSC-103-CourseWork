public class BinarySearch {
    public static int search(Comparable[] array, int n, Comparable key) {
        int lo = 0;
        int hi = n - 1;
        int mid;

        while (hi >= lo) {
            mid = (hi + lo) / 2;
            int comparison = key.compareTo(array[mid]); // Compare key with the middle element

            if (comparison == 0) return mid; // Key found
            if (comparison < 0) hi = mid - 1; // Search lower half
            else lo = mid + 1; // Search upper half
        }
        return -1; // Key not found
    }
}
