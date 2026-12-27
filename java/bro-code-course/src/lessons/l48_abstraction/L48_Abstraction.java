package lessons.l48_abstraction;

public class L48_Abstraction{
    public static void main(String[] args) {
        
        Circle circle = new Circle(3);
        Triangle triangle = new Triangle(4, 5);
        Rectangle rectangle = new Rectangle(6, 7);

        System.out.printf("%.1f\n", circle.area());
        System.out.println(triangle.area());
        System.out.println(rectangle.area());
    }
}
