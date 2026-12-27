package lessons.l46_method_overriding;

public class Fish extends Animal{

    @Override
    void move(){
        System.out.println("This animal is swimming");
    }
}
