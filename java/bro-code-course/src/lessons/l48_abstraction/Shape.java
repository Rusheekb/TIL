package lessons.l48_abstraction;

public abstract class Shape {

    abstract double area(); // Abstract method

    void display(){ // Concrete method
        System.out.println("This is a shape");
    }
}
