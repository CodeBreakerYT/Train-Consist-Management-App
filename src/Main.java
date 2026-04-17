// ---------------- UC16: Bubble Sort Implementation ----------------

<<<<<<< Updated upstream
class BubbleSortUtil {

    // Bubble Sort method
    public static void bubbleSort(int[] arr) {
        int n = arr.length;

        // Outer loop → number of passes
        for (int i = 0; i < n - 1; i++) {

            // Inner loop → compare adjacent elements
            for (int j = 0; j < n - 1 - i; j++) {

                // If current > next → swap
                if (arr[j] > arr[j + 1]) {

                    // Swap logic
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
=======
// ---------------- UC20: Defensive Search ----------------

class SafeSearchUtil {

    public static boolean searchBogie(String[] bogieIds, String key) {

        // 🔥 FAIL-FAST CHECK
        if (bogieIds == null || bogieIds.length == 0) {
            throw new IllegalStateException("Search cannot be performed: No bogies available in the train");
        }

        // Linear search (can reuse UC18 logic)
        for (String id : bogieIds) {
            if (id.equals(key)) {
                return true;
>>>>>>> Stashed changes
            }
        }
    }

<<<<<<< Updated upstream
    // Utility to print array
    public static void printArray(int[] arr) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
=======
        return false;
>>>>>>> Stashed changes
    }
}

// ---------------- MAIN ----------------
public class Main {
    public static void main(String[] args) {

<<<<<<< Updated upstream
        int[] capacities = {72, 56, 24, 70, 60};

        System.out.print("Before Sorting: ");
        BubbleSortUtil.printArray(capacities);

        BubbleSortUtil.bubbleSort(capacities);

        System.out.print("After Sorting: ");
        BubbleSortUtil.printArray(capacities);
=======
        // Case 1: Empty array → should fail fast
        String[] emptyTrain = {};

        try {
            SafeSearchUtil.searchBogie(emptyTrain, "BG101");
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println();

        // Case 2: Valid search → should work
        String[] bogies = {"BG101","BG205","BG309"};

        boolean found = SafeSearchUtil.searchBogie(bogies, "BG205");

        if (found) {
            System.out.println("Bogie found");
        } else {
            System.out.println("Bogie not found");
        }
>>>>>>> Stashed changes
    }
}