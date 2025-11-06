package week6_hw;

import java.util.Scanner;

public class SwitchStatement {
    public static void main(String[] args) {
        // declare scanner
        Scanner sc = new Scanner(System.in);

        // Input a single alphabet
        System.out.print("Enter an alphabet from A to F: ");
        char alphabet = sc.next().toUpperCase().charAt(0); // Convert input to uppercase

        // Call the separate method to print city name
        printCityNameSwitch(alphabet);

        sc.close();
    }

    // Separate method using switch statement
    public static void printCityNameSwitch(char alphabet) {
        switch (alphabet) {
            case 'A':
                System.out.println("A → Ahmedabad");
                break;
            case 'B':
                System.out.println("B → Bangalore");
                break;
            case 'C':
                System.out.println("C → Chennai");
                break;
            case 'D':
                System.out.println("D → Delhi");
                break;
            case 'E':
                System.out.println("E → Ernakulam");
                break;
            case 'F':
                System.out.println("F → Faridabad");
                break;
            default:
                System.out.println("Invalid entry! Please enter an alphabet between A and F.");
        }
    }
}


