import java.util.Scanner;

public class CircleArea {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for the radius
        System.out.print("Enter the radius of the circle: ");
        double radius = scanner.nextDouble();

        // Calculate the area using Math.PI
        double area = Math.PI * Math.pow(radius, 2);

        // Display the result formatted to 2 decimal places
        System.out.printf("The area of the circle is: %.2f%n", area);

        // Close the scanner
        scanner.close();
    }
}
