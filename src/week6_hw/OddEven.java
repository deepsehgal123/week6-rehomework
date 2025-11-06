package week6_hw;

import java.util.Scanner;

public class OddEven {

    public static void main(String[] args) {
        //create a scanner
        Scanner sc = new Scanner(System.in);
        System.out.println(" please enter number and check it is odd or even" );
        int number = sc.nextInt(); // input from user
        oddEven(number); // Call method
        sc.close(); // scanner close
    }
    //Method for check the even / odd number
    public static void oddEven(int num) {
        if (num % 2 ==0) {
            System.out.println("Enter number is Even");
        } else {
            System.out.println("Enter number is odd");

        }
    }
}
