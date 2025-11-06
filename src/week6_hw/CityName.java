package week6_hw;

import java.util.Scanner;

public class CityName {
    public static void main(String[] args) {
        //Declare scanner
        Scanner sc = new Scanner(System.in);
        // Input a single alphabet
        System.out.print("Enter an alphabet from A to F: ");
        char alphabet = sc.next().toUpperCase().charAt(0); // Convert to uppercase

        // Call separate method to print city name
        printCityName(alphabet);

        sc.close();
    }

    // Separate method with logic using if-else
    public static void printCityName(char alphabet) {
        if (alphabet == 'A') {
            System.out.println("A → Ahmedabad");
        } else if (alphabet == 'B') {
            System.out.println("B → Bangalore");
        } else if (alphabet == 'C') {
            System.out.println("C → Chennai");
        } else if (alphabet == 'D') {
            System.out.println("D → Delhi");
        } else if (alphabet == 'E') {
            System.out.println("E → Ernakulam");
        } else if (alphabet == 'F') {
            System.out.println("F → Faridabad");
        } else {
            System.out.println("Invalid entry! Please enter an alphabet between A and F.");
        }
    }
}



