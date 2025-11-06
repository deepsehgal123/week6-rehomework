package week6_hw;

import java.util.Arrays;

public class SortArrays {

    public static void main(String[] args) {

            // Numeric array
            int[] numbers = {10, 15, 29, 33, 57, 5};

            // String array
            String[] names = {"Zara", "Catalina", "John", "Leo", "Smith"};

            // Call separate methods to sort both arrays
            sortNumericArray(numbers);
            sortStringArray(names);
        }

        // Separate method to sort numeric array
        public static void sortNumericArray(int[] array) {
            Arrays.sort(array); // built-in sorting method
            System.out.println("Sorted Numeric Array: " + Arrays.toString(array));
        }

        // Separate method to sort string array
        public static void sortStringArray(String[] array) {
            Arrays.sort(array); // built-in sorting method
            System.out.println("Sorted String Array: " + Arrays.toString(array));
        }
    }

