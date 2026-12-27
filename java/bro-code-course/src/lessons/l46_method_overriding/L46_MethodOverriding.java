package lessons.l46_method_overriding;

public class L46_MethodOverriding{
    public static void main(String[] args) {
        
        Dog dog = new Dog();
        Cat cat = new Cat();
        Fish fish = new Fish();

        dog.move();
        cat.move();
        fish.move();
    }
}
