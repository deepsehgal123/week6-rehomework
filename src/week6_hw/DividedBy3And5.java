package week6_hw;

public class DividedBy3And5 {
    public static void main(String[] args) {
        // Call the separate method to print numbers
        printDivisibleNumbers();
    }

    // Separate method to print numbers divisible by 3 and 5 separately
    public static void printDivisibleNumbers() {
        System.out.println("Numbers divisible by 3 are:");
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0) {
                System.out.print(i + " ");
            }
        }

        System.out.println("\n\nNumbers divisible by 5 are:");
        for (int i = 1; i <= 100; i++) {
            if (i % 5 == 0) {
                System.out.print(i + " ");
            }
        }

        System.out.println(); // move to next line after output
    }
}

