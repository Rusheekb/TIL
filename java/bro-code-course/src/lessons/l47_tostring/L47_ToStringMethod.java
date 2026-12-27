package lessons.l47_tostring;

public class L47_ToStringMethod{
    public static void main(String[] args) {
        
        Car car1 = new Car("Ford", "Mustang", 2025, "Red");
        Car car2 = new Car("Chevrolet", "Corvette", 2026, "Blue");

        System.out.println(car1);
        System.out.println(car2);
    }
}
