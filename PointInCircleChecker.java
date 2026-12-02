
import java.util.Scanner;

public class PointInCircleChecker {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        
        System.out.print("Enter a point with two coordinates: ");
        double x = scan.nextDouble();
        double y = scan.nextDouble();

        
        double distance = Math.sqrt(x * x + y * y);

        
        if (distance <= 10) {
            System.out.println("Point (" + x + ", " + y + ") is in the circle");
        } else {
            System.out.println("Point (" + x + ", " + y + ") is not in the circle");
        }

        scan.close();
    }
}
