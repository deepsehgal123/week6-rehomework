package week6_hw;

import java.util.Scanner;

public class SalesCommission {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input seller details
        System.out.print("Enter Sales ID: ");
        int salesId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Seller Name: ");
        String sellerName = sc.nextLine();

        System.out.print("Enter Sales Amount: ");
        double salesAmount = sc.nextDouble();

        System.out.print("Enter Basic Salary: ");
        double basicSalary = sc.nextDouble();

        // Call the separate method to calculate and display commission
        calculateCommission(salesId, sellerName, salesAmount, basicSalary);

        sc.close();
    }

    // Separate method to calculate commission
    public static void calculateCommission(int salesId, String sellerName, double salesAmount, double basicSalary) {
        double commission;

        // Determine commission based on sales amount
        if (salesAmount >= 50000) {
            commission = salesAmount * 0.35;
        } else if (salesAmount >= 30000) {
            commission = salesAmount * 0.20;
        } else if (salesAmount >= 20000) {
            commission = salesAmount * 0.10;
        } else if (salesAmount >= 10000) {
            commission = salesAmount * 0.05;
        } else {
            commission = salesAmount * 0.02;
        }

        // Print seller details and commission
        System.out.println("_______________________________");
        System.out.println("|       Sales Commission       |");
        System.out.println("|______________________________|");
        System.out.println("| Sales ID    : " + salesId + "              |");
        System.out.println("| Seller Name : " + sellerName + "           |");
        System.out.println("|______________________________|");
        System.out.println("| Sales Amount : " + salesAmount + "       |");
        System.out.println("| Basic Salary : " + basicSalary + "       |");
        System.out.println("|______________________________|");
        System.out.println("| Commission   : " + commission + "       |");
        System.out.println("|==============================|");
    }
}

