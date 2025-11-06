package week6_hw;

import java.util.Scanner;

public class OddEvenNumber {
    public static void main(String[] args) {
        //Declare scanner
        Scanner sc = new Scanner(System.in);

        // Input a number
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        // Call the separate method to check odd/even
        checkOddEven(number);

        sc.close();
    }

    // Separate method containing the logic to check odd or even
    public static void checkOddEven(int number) {
        if (number % 2 == 0) {
            System.out.println(number + " is even.");
        } else {
            System.out.println(number + " is odd.");
        }
    }
}

