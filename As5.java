public class Finder {

    public int findLargest(int num1, int num2, int num3) {
        int largest = num1;
        
        if (num2 > largest) {
            largest = num2;
        }
        
        if (num3 > largest) {
            largest = num3;
        }
        
        return largest;
    }
    
    public static void main(String[] args) {

        Finder finder = new Finder();
        
    
        int a = 30;
        int b = 40;
        int c = 20;
        
   
        int largest = finder.findLargest(a, b, c);
   
        System.out.println("Numbers: " + a + ", " + b + ", " + c);
        System.out.println("The largest number is: " + largest);
    }
}