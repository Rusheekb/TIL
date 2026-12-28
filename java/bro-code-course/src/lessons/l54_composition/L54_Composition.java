package lessons.l54_composition;

public class L54_Composition{
    public static void main(String[] args) {
        
        Car car = new Car("Corvette", 2025, "V8");

        System.out.println(car.model);
        System.out.println(car.year);
        System.out.println(car.engine.type);

        car.start();
    }
}
