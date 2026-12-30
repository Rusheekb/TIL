package lessons.l51_runtime_polymorphism;
import java.util.Scanner;

public class L51_RuntimePolymorphism{
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        Animal animal;

        System.out.print("Would you like a dog or a cat? (1 = dog, 2 = cat): ");
        int choice = scanner.nextInt();

        if(choice == 1){
            animal = new Dog();
            animal.speak();
        } else if(choice == 2){
            animal = new Cat();
            animal.speak();
        }

        scanner.close();
    }
}
