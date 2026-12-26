package lessons;
import java.util.Arrays;

public class L31_Arrays{
    public static void main(String[] args) {
        
        String[] fruits = {"apple", "orange", "banana", "pineapple"};

        int numOfFruits = fruits.length;
        Arrays.sort(fruits);

        for(int i = 0; i < numOfFruits; i++){
            System.out.print(fruits[i] + " ");
        }
        System.out.println();

        for(String fruit : fruits){
            System.out.println(fruit);
        }
    }
}
