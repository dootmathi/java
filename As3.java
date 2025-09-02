import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println(" SIMPLE CALCULATOR ");
        System.out.println("Available Operations:");
        System.out.println("+ : Addition");
        System.out.println("- : Subtraction");
        System.out.println("* : Multiplication");
        System.out.println("/ : Division");
        System.out.println("% : Modulus");
        System.out.println("=========================");
        
   
        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();
        
    
        System.out.print("Enter operator (+, -, *, /, %): ");
        char operator = scanner.next().charAt(0);
        
    
        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();
        
        double result;
        
 
        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println(result);
                break;
                
            case '-':
                result = num1 - num2;
                 System.out.println(result);
                break;
                
            case '*':
                result = num1 * num2;
              System.out.println(result);
                break;
                
            case '/':
         
                    result = num1 / num2;
                    System.out.println(result);
            
                break;
                
            case '%':
        
                    result = num1 % num2;
             System.out.println(result);
                break;
                
            default:
                System.out.println("Error: Invalid operator! Please use +, -, *, /, or %");
                break;
        }
        
        scanner.close();
    }
}