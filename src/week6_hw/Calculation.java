package week6_hw;

import java.util.Scanner;

public class Calculation {
    public static void main(String[] args) {
        //Declare scanner
        Scanner sc = new Scanner(System.in);

        // Input two numbers
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        // Input operator
        System.out.print("Enter an operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        // Call the separate method to perform calculation
        calculate(num1, num2, operator);

        sc.close();
    }

    // Separate method containing the logic for calculation
    public static void calculate(double num1, double num2, char operator) {
        double result;

        if (operator == '+') {
            result = num1 + num2;
            System.out.println("Result: " + num1 + " + " + num2 + " = " + result);
        } else if (operator == '-') {
            result = num1 - num2;
            System.out.println("Result: " + num1 + " - " + num2 + " = " + result);
        } else if (operator == '*') {
            result = num1 * num2;
            System.out.println("Result: " + num1 + " * " + num2 + " = " + result);
        } else if (operator == '/') {
            if (num2 == 0) {
                System.out.println("Error: Division by zero is not allowed!");
            } else {
                result = num1 / num2;
                System.out.println("Result: " + num1 + " / " + num2 + " = " + result);
            }
        } else {
            System.out.println("Invalid operator! Please enter one of +, -, *, /.");
        }
    }
}



