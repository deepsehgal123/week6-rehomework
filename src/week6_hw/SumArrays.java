package week6_hw;

public class SumArrays {
    public static void main(String[] args) {

        //numeric array
        int[] num = {10,20,30,40,50};

        //call separate method to calculate sum
        int total = sumArray(num);

        // Print the sum
        System.out.println("Sum of array elements: " + total);
    }

    //separate method to calculate sum of array
    public static int sumArray(int[] array) {
        int sum = 0;
        for (int num : array) {
            sum += num; // add each element to sum
        }
        return sum; // return the total sum
    }

}

