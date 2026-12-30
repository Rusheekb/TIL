package lessons.l63_anonymous_classes;

public class L63_AnonymousClasses{
    public static void main(String[] args) {
        
        Dog dog1 = new Dog();
        Dog dog2 = new Dog(){
            @Override
            void speak(){
                System.out.println("Scooby Doo says *Ruh Roh*");
            }
        };

        dog1.speak();
        dog2.speak();
    }
}
