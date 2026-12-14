/*
Student Name: Amio, Rob Evans Buenafe
Course: BS Information Technology
Activity: Java - 2 DIMENSIONAL
Exercise: Task 1
Description: Create a 3x3 two-dimensional array
that allows the user to input 9 integer elements.
The program displays the entered numbers in matrix format and
calculates the sum of each row, each column, and both diagonals.
*/

import java.util.Scanner;

public class TwoDim {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] twoDim = new int[3][3];

        System.out.println("Input 9 Elements:");
        for (int row = 0; row < twoDim.length; row++) {
            for (int col = 0; col < twoDim[row].length; col++) {
                twoDim[row][col] = scanner.nextInt();
            }
        }

        System.out.println("");
        System.out.println("Here are the Numbers and the required outputs:");
        System.out.println("=========================================");
        System.out.println("");

        System.out.println("\t\t\tRow Sum:");
        int[] colSum = new int[3];
        int primaryDiagonalSum = 0;
        int secondaryDiagonalSum = 0;

        for (int row = 0; row < twoDim.length; row++) {
            int rowSum = 0;
            for (int col = 0; col < twoDim[row].length; col++) {
                System.out.printf("%6d", twoDim[row][col]);
                rowSum += twoDim[row][col];
                colSum[col] += twoDim[row][col];

                if (row == col) {
                    primaryDiagonalSum += twoDim[row][col];
                }
                if (row + col == twoDim.length - 1) {
                    secondaryDiagonalSum += twoDim[row][col];
                }
            }
            System.out.printf("%10d%n\n", rowSum);
        }

        System.out.print("Column Sum: ");
        for (int col = 0; col < colSum.length; col++) {
            System.out.print("  " + colSum[col]);
        }
        System.out.println();
        System.out.println("Primary Diagonal Sum: " + primaryDiagonalSum);
        System.out.println("Secondary Diagonal Sum: " + secondaryDiagonalSum);

        scanner.close();
    }
}