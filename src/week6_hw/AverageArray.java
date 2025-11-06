package week6_hw;

public class AverageArray {
    public static void main(String[] args) {

        // Step 1: Create a numeric array
        int[] numbers = {10, 20, 30, 40, 50};

        // Step 2: Call the separate method to calculate average
        double average = calculateAverage(numbers);

        // Step 3: Print the average
        System.out.println("Average of array elements: " + average);
    }

    // Step 4: Separate method to calculate average
    public static double calculateAverage(int[] array) {
        int sum = 0;
        for (int num : array) {
            sum += num; // add each element to sum
        }
        return (double) sum / array.length; // calculate and return average
    }
}