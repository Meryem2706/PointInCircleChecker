// Student Name: Meryem Belinay Sahin
// Student ID: 23000456
// CMPE 211 - Lab 2 Task 1
// Program purpose: Checks whether a point (x, y) is inside a circle with center (0, 0) and radius 10

import java.util.Scanner;

public class Lab2Task1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Prompt user to enter x and y coordinates
        System.out.print("Enter a point with two coordinates: ");
        double x = scan.nextDouble();
        double y = scan.nextDouble();

        // Calculate distance from center (0, 0) using distance formula: sqrt(x^2 + y^2)
        double distance = Math.sqrt(x * x + y * y);

        // Check if the calculated distance is less than or equal to radius 10
        if (distance <= 10) {
            System.out.println("Point (" + x + ", " + y + ") is in the circle");
        } else {
            System.out.println("Point (" + x + ", " + y + ") is not in the circle");
        }

        scan.close();
    }
}