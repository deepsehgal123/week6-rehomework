package week6_hw;

import java.util.Scanner;

public class WeekDays {
    public static void main(String[] args) {
        //Declare Scanner
        Scanner sc = new Scanner(System.in);

        // input number between 1  and 7
        System.out.println("Enter a number between 1 and 7:");
        int dayNumber = sc.nextInt();

        // Call the separate method to print day name
        printDayName(dayNumber);

        sc.close();
    }

    // Separate method using switch to find day name
    public static void printDayName(int dayNumber) {

            switch (dayNumber) {
                case 1:
                    System.out.println("MONDAY");
                    break;
                case 2:
                    System.out.println("TUESDAY");
                    break;
                case 3:
                    System.out.println("WEDNESDAY");
                    break;
                case 4:
                    System.out.println("THURSDAY");
                    break;
                case 5:
                    System.out.println("FRIDAY");
                    break;
                case 6:
                    System.out.println("SATURDAY");
                    break;
                case 7:
                    System.out.println("SUNDAY");
                    break;
                default:
                    System.out.println("Week contains 1 to 7 days.");
            }
        }
    }




