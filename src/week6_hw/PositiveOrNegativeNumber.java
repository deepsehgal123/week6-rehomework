package week6_hw;

import java.util.Scanner;

public class PositiveOrNegativeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input from user
        System.out.print("Enter any number: ");
        int number = sc.nextInt();

        // Call the separate method to check the number
        checkNumberType(number);

        sc.close();
    }

    // Separate method with logic
    public static void checkNumberType(int number) {
        if (number > 0) {
            System.out.println(number + " is a POSITIVE number.");
        } else if (number < 0) {
            System.out.println(number + " is a NEGATIVE number.");
        } else {
            System.out.println(number + " is ZERO.");
        }
    }
}


