import java.util.*;

public class prblm6 {

    public static void linearSearch(int[] arr, int target) {
        int comparisons = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;

            if (arr[i] == target) {
                System.out.println("\nLinear Search: Found at index " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\nLinear Search: Not Found");
        }

        System.out.println("Comparisons: " + comparisons);
        System.out.println("Time Complexity: O(n)");
    }

    public static int findInsertionPoint(int[] arr, int target, Counter counter) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            counter.count++;
            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return low;
    }

    public static int findFloor(int[] arr, int target, Counter counter) {
        int low = 0, high = arr.length - 1;
        int floor = -1;

        while (low <= high) {
            counter.count++;
            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                return arr[mid];
            } else if (arr[mid] < target) {
                floor = arr[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return floor;
    }

    public static int findCeiling(int[] arr, int target, Counter counter) {
        int low = 0, high = arr.length - 1;
        int ceil = -1;

        while (low <= high) {
            counter.count++;
            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                return arr[mid];
            } else if (arr[mid] > target) {
                ceil = arr[mid];
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ceil;
    }

    static class Counter {
        int count = 0;
    }

    public static void main(String[] args) {

        int[] risks = {10, 25, 50, 100};

        int target = 30;

        linearSearch(risks, target);

        Counter counter = new Counter();

        int insertionPoint = findInsertionPoint(risks, target, counter);
        int floor = findFloor(risks, target, counter);
        int ceil = findCeiling(risks, target, counter);

        System.out.println("\nBinary Search Results:");
        System.out.println("Insertion Point Index: " + insertionPoint);
        System.out.println("Floor (<= target): " + floor);
        System.out.println("Ceiling (>= target): " + ceil);
        System.out.println("Comparisons: " + counter.count);
        System.out.println("Time Complexity: O(log n)");
    }
}