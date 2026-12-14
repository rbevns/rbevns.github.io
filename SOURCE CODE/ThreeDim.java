/*
Student Name: Amio, Rob Evans Buenafe
Course: BS Information Technology
Activity: Java - 3 DIMENSIONAL
Exercise: Task 2
Description: Create a 2x2x2 three-dimensional array
that allows the user to input 8 integer elements across 2 layers,
calculates the total sum of all elements, and asks whether to repeat.
*/

import java.util.Scanner;

public class ThreeDim {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String choice;

        do {
            int[][][] threeDim = new int[2][2][2];
            int total = 0;

            System.out.println("Enter the values of arrays");
            for (int layer = 0; layer < threeDim.length; layer++) {
                System.out.println("\nLayer[" + layer + "]:");
                for (int row = 0; row < threeDim[layer].length; row++) {
                    for (int col = 0; col < threeDim[layer][row].length; col++) {
                        System.out.print("Element[" + layer + "][" + row + "][" + col + "]: ");
                        threeDim[layer][row][col] = scanner.nextInt();
                        total += threeDim[layer][row][col];
                    }
                }
            }

            System.out.println("\nArray has 8 number of elements.");
            System.out.println("The total: " + total);

            System.out.print("\nDo you want to try again? [Y/N]: ");
            choice = scanner.next();
        } while (choice.equalsIgnoreCase("y") || choice.equalsIgnoreCase("yes"));

        System.out.println("Ended.");
        scanner.close();
    }
}