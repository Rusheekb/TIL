package lessons;
import java.util.InputMismatchException;
import java.util.Scanner;

public class L57_ExceptionHandling{
    public static void main(String[] args) {
        
        try(Scanner scanner = new Scanner(System.in);) {
            System.out.print("Enter a number: ");
            int number = scanner.nextInt();
            System.out.println(number);
        } catch(ArithmeticException e){
            System.out.println("You can't divide by zero");
        } catch(InputMismatchException e){
            System.out.println("That wasn't a number");
        } catch (Exception e){
            // safety net - unclear source of error
            System.out.println("Something went wrong");
        } finally {
            //scanner.close(); - try with resources automatically closes this
            System.out.println("This always executes");
        }
    }
}
