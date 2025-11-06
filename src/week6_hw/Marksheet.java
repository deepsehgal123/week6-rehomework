package week6_hw;

import java.util.Scanner;

public class Marksheet {
    public static void main(String[] args) {
        // Declare scanner
        Scanner sc = new Scanner(System.in);
        //input the student details
        System.out.println("Enter student Name");
        String name = sc.nextLine();

        System.out.println("Enter Roll Number");
        int rollNo = sc.nextInt();

        System.out.println("Enter Math marks");
        int math = sc.nextInt();

        System.out.println("Enter Science marks");
        int science = sc.nextInt();

        System.out.println("Enter English marks");
        int english = sc.nextInt();

        // Call the separate method to process and print mark sheet
        generateMarkSheet(name, rollNo, math, science, english);

        sc.close();
    }

    // Separate method containing the logic
    public static void generateMarkSheet(String name, int rollNo, int math, int science, int english) {

        // Validate marks
        if (math < 0 || math > 100 || science < 0 || science > 100 || english < 0 || english > 100) {
            System.out.println("Invalid Input, Marks should be between 0 to 100");
            return;
        }

        // Calculate total and percentage
        int total = math + science + english;
        double percentage = total / 3.0;

        // Determine result
        String result = (percentage >= 35) ? "Pass" : "Fail";

        // Determine grade
        String grade;
        if (percentage >= 80) {
            grade = "A+";
        } else if (percentage >= 60) {
            grade = "A";
        } else if (percentage >= 50) {
            grade = "B";
        } else if (percentage >= 35) {
            grade = "C";
        } else {
            grade = "F";
        }

        // Print mark sheet
        System.out.println("_______________________________");
        System.out.println("|          Mark Sheet          |");
        System.out.println("|______________________________|");
        System.out.println("| Name      : " + name + "               |");
        System.out.println("| Roll No   : " + rollNo + "               |");
        System.out.println("|______________________________|");
        System.out.println("| Subjects : Marks             |");
        System.out.println("|______________________________|");
        System.out.println("| Math     : " + math + "               |");
        System.out.println("| Science  : " + science + "               |");
        System.out.println("| English  : " + english + "               |");
        System.out.println("|______________________________|");
        System.out.println("| Total    : " + total + "               |");
        System.out.println("|______________________________|");
        System.out.println("| Percentage : " + percentage + "          |");
        System.out.println("| Result     : " + result + "            |");
        System.out.println("| Grade      : " + grade + "             |");
        System.out.println("|______________________________|");
    }
}




