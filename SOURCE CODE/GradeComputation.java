/*
Student Name: Amio, Rob Evans Buenafe
Course: BS Information Technology
Activity: Java - JAVAMETHODS
Exercise: Task 3
Description: The objective of this program is to create a student grade computation system using Java methods.
It allows the user to enter the student's information and three grades.
The program calculates the average, determines whether the student passed or failed, and displays the equivalent letter grade.
This activity demonstrates how methods can be used to perform calculations, process information, and display results.
*/

import java.util.Scanner;

public class GradeComputation {
    // Method 1: Calculate average of three grades
    public static double getAverage(double grade1, double grade2, double grade3) {
        double average = (grade1 + grade2 + grade3) / 3.0;
        return average;
    }

    // Method 2: Determine Passed or Failed remarks
    public static String getRemarks(double average) {
        if (average >= 60) {
            return "Passed";
        } else {
            return "Failed";
        }
    }

    // Method 3: Determine equivalent letter grade
    public static String getEquiv(double average) {
        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    // Method 4: Display computed average, remarks, and letter grade
    public static void displayResult(double tempAverage) {
        String remarks = getRemarks(tempAverage);
        String letterGrade = getEquiv(tempAverage);
        System.out.println("Average is " + tempAverage);
        System.out.println("Remarks: " + remarks);
        System.out.println("Letter Grade is " + letterGrade);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Student Number: ");
        String studentNumber = input.nextLine();

        System.out.print("Enter Student Name: ");
        String studentName = input.nextLine();

        System.out.print("Enter Course: ");
        String course = input.nextLine();

        System.out.print("Enter Year Level: ");
        String yearLevel = input.nextLine();

        System.out.println("Student Number: " + studentNumber);
        System.out.println("Student Name: " + studentName);
        System.out.println("Course: " + course);
        System.out.println("Year Level: " + yearLevel);
        System.out.println("=========================================");

        System.out.print("Enter grade 1: ");
        double grade1 = input.nextDouble();

        System.out.print("Enter grade 2: ");
        double grade2 = input.nextDouble();

        System.out.print("Enter grade 3: ");
        double grade3 = input.nextDouble();

        System.out.println("=========================================");
        double average = getAverage(grade1, grade2, grade3);
        displayResult(average);

        input.close();
    }
}