import java.util.Scanner;

public class CircleCalculator {
    

    public static double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }
    

    public static double calculateCircumference(double radius) {
        return 2 * Math.PI * radius;
    }
    

    public static void displayResults(double radius, double area, double circumference) {
      
        System.out.println("Radius: " + radius);
        System.out.printf("Area: %.2f\n", area);
        System.out.printf("Circumference: %.2f\n", circumference);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the radius of the circle: ");
        double radius = scanner.nextDouble();
   
        double area = calculateArea(radius);
        double circumference = calculateCircumference(radius);
    
        displayResults(radius, area, circumference);
        
        scanner.close();
    }
}