package lessons;

import java.util.Random;

public class Lesson08_RandomNumbers{
    public static void main(String[] args){

        Random random = new Random();

        int dice;
        double number;
        boolean isHeads;

        dice = random.nextInt(1,7);
        number = random.nextDouble(1.00, 7.00);
        isHeads = random.nextBoolean();

        System.out.println(dice);
        System.out.println(number);
        if(isHeads){
            System.out.println("Heads");
        } else {
            System.out.println("Tails");
        }
    }
}