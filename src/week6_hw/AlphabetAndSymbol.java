package week6_hw;

import java.util.Scanner;

public class AlphabetAndSymbol {
    public static void main(String[] args) {
        //Dec;are scanner
        Scanner sc = new Scanner(System.in);

        // Input a single character from the user
        System.out.print("Enter any character: ");
        char ch = sc.next().charAt(0);

        // Call the separate method to check the character type
        checkCharacterType(ch);

        sc.close();
    }

    // Separate method containing the logic
    public static void checkCharacterType(char ch) {
        if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
            System.out.println(ch + " is an Alphabet.");
        } else if (ch >= '0' && ch <= '9') {
            System.out.println(ch + " is a Number.");
        } else {
            System.out.println(ch + " is a Symbol.");
        }
    }
}



