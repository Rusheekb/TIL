package lessons;
import java.util.Scanner;

public class Lesson09_MathClass {
    public static void main(String[] args){

        System.out.println(Math.PI); // prints value of pi
        System.out.println(Math.E); // prints value of eulers number

        double result;

        result = Math.pow(2, 3); // 2 to the power of 3: 8.0
        result = Math.abs(-5); // absolute value: 5.0
        result = Math.sqrt(9); // square root: 3.0
        result = Math.round(3.14); // round value: 3.0
        result = Math.ceil(3.14); // round to ceiling: 4.0
        result = Math.floor(3.14); // round to floor: 3.0
        result = Math.max(10, 20); // max value of the two
        result = Math.min(10, 20); // min value of the two

        System.out.println(result);

        // Hypotenuse c = Math.sqrt(a^2 + b^2)
        Scanner scanner = new Scanner(System.in);

        double a;
        double b;
        double c;

        System.out.print("Enter the length of side A: ");
        a = scanner.nextDouble();

        System.out.print("Enter the length of side B: ");
        b = scanner.nextDouble();
        
        c = Math.sqrt(Math.pow(a,2) + Math.pow(b, 2));

        System.out.println("The hypotenuse (side c) is " + c);


        scanner.close();
    }
}