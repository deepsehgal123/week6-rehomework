package week6_hw;

import java.util.Scanner;

public class NumberOfDayInMonth {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input month and year
        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter year (1-9999): ");
        int year = sc.nextInt();

        // Call getDaysInMonth method and store result
        int days = getDaysInMonth(month, year);

        // Display result
        if (days == -1) {
            System.out.println("Invalid input.");
        } else {
            System.out.println("Number of days: " + days);
        }

        sc.close();
    }

    // Method to check if a year is a leap year
    public static boolean isLeapYear(int year) {
        if (year < 1 || year > 9999) {
            return false; // year out of valid range
        }
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    // Method to get number of days in a month
    public static int getDaysInMonth(int month, int year) {
        if (month < 1 || month > 12 || year < 1 || year > 9999) {
            return -1; // invalid month or year
        }

        int days;
        switch (month) {
            case 1: // January
            case 3: // March
            case 5: // May
            case 7: // July
            case 8: // August
            case 10: // October
            case 12: // December
                days = 31;
                break;
            case 4: // April
            case 6: // June
            case 9: // September
            case 11: // November
                days = 30;
                break;
            case 2: // February
                if (isLeapYear(year)) {
                    days = 29;
                } else {
                    days = 28;
                }
                break;
            default:
                days = -1; // This should not happen
        }

        return days;
    }
}

