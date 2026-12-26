package lessons;
import java.util.Scanner;

public class L33_SearchArray{
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
        int[] numbers = {1, 9, 2, 8, 3, 5, 4};
        String[] fruits = {"apple", "orange", "banana"};
        boolean isFound = false;

        System.out.print("Enter a number to search for: ");
        int target = scanner.nextInt();

        System.out.print("Enter a fruit to search for: ");
        String target2 = scanner.nextLine();

        for(int i = 0; i < numbers.length; i++){
            if(target == numbers[i]){
                System.out.println("Element found at index: " + i);
                isFound = true;
                break;
            }
        }

        for(int j = 0; j < fruits.length; j++){
            if(fruits[j].equals(target2)){
                System.out.println("Element found at index: " + j);
                isFound = true;
                break;
            }
        }
        
        if(!isFound){
            System.out.println("Element not found in the array");
        }

        scanner.close();

    }
}
