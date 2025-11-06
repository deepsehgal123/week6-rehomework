package week6_hw;

public class ArrayContains {
    public static void main(String[] args) {
        // Step 1: Create an array
        int[] numbers = {10, 20, 30, 40, 50};

        // Step 2: Define the value to check
        int valueToCheck = 30;

        // Step 3: Call method to check if array contains the value
        boolean contains = containsValue(numbers, valueToCheck);

        // Step 4: Print result
        if (contains) {
            System.out.println(valueToCheck + " is present in the array.");
        } else {
            System.out.println(valueToCheck + " is NOT present in the array.");
        }
    }

    // Separate method to check if array contains a value
    public static boolean containsValue(int[] array, int value) {
        for (int num : array) {
            if (num == value) {
                return true; // value found
            }
        }
        return false; // value not found
    }
}


