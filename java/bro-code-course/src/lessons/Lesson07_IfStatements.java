package lessons;

import java.util.Scanner;

public class Lesson07_IfStatements{
    public static void main(String[] args){
        
        Scanner scanner = new Scanner(System.in);

        String name;
        int age;
        boolean isStudent;

        System.out.print("Enter your name: ");
        name = scanner.nextLine();

        System.out.print("Enter your age: ");
        age = scanner.nextInt();

        System.out.print("Are you a student (true/false): ");
        isStudent = scanner.nextBoolean();


        //User's name
        if(name.isEmpty()){ // another way to write name == ""
            System.out.println("You didn't enter your name");
        } else {
            System.out.println("Hello " + name + "!");
        }


        //User's age
        if(age >= 18){
            System.out.println("You are an adult!");
        } 
        else if(age < 0){
            System.out.println("You haven't been born yet");
        }
        else if(age == 0) { // = for assignment, == for comparison
            System.out.println("You are a baby");
        }
        else {
            System.out.println("You are not an adult");
        }

        //User isStudent
        
        if(isStudent){ //instead of isStudent == true
            System.out.println("You are a student!");
        } else{
            System.out.println("You are not a student!");
        }

        scanner.close();
    }
}