package week6_hw;

import java.util.Scanner;

public class SalarySlip {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input employee details
        System.out.print("Enter Employee ID: ");
        int empId = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Employee Name: ");
        String empName = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double basicSalary = sc.nextDouble();

        // Call the separate method to calculate and print salary slip
        generateSalarySlip(empId, empName, basicSalary);

        sc.close();
    }

    // Separate method to calculate and print salary slip
    public static void generateSalarySlip(int empId, String empName, double basicSalary) {

        // Calculations
        double HRA = basicSalary * 0.10; // 10%
        double TA = basicSalary * 0.08;  // 8%
        double DA = basicSalary * 0.09;  // 9%
        double PF = basicSalary * 0.20;  // 20%
        double grossSalary = basicSalary + HRA + TA + DA - PF;

        // Print salary slip
        System.out.println("_______________________________");
        System.out.println("|          Salary Slip         |");
        System.out.println("|______________________________|");
        System.out.println("| Employee ID   : " + empId + "            |");
        System.out.println("| Employee Name : " + empName + "           |");
        System.out.println("|______________________________|");
        System.out.println("| Basic Salary  : " + basicSalary + "       |");
        System.out.println("| HRA 10%       : " + HRA + "        |");
        System.out.println("| TA 8%         : " + TA + "        |");
        System.out.println("| DA 9%         : " + DA + "        |");
        System.out.println("| PF - 20%      : " + PF + "        |");
        System.out.println("|______________________________|");
        System.out.println("| Gross Salary  : " + grossSalary + "       |");
        System.out.println("|==============================|");
    }
}


