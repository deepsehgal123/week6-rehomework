package week6_hw;

import java.util.Scanner;

public class LeapYear {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input year
        System.out.print("Enter a year: ");
        int year = sc.nextInt();

        // Call the separate method to check leap year
        boolean leap = checkLeapYear(year);

        // Display result
        if (leap) {
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }

        sc.close();
    }

    // Separate method containing the logic to check leap year
    public static boolean checkLeapYear(int year) {
        // Leap year logic: divisible by 4 and (not divisible by 100 unless divisible by 400)
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            return true; // It's a leap year
        } else {
            return false; // Not a leap year
        }
    }
}
