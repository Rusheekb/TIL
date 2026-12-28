package lessons.l51_runtime_polymorphism;

public class Dog extends Animal{

    @Override
    void speak(){
        System.out.println("The dog goes *woof*");
    }
}
