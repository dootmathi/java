import java.util.Scanner;

public class Ass1 {
    public static void main(String[] args) {
      
        Scanner scanner = new Scanner(System.in);
        

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
    
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        
   
        System.out.print("Enter your height (in meters): ");
        float height = scanner.nextFloat();
        
     
        scanner.nextLine();
        
     
        System.out.print("Enter your city: ");
        String city = scanner.nextLine();
        
   
     
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height + " meters");
        System.out.println("City: " + city);
        
      
        scanner.close();
    }
}