package lessons.l52_getters_setters;

public class L52_GettersAndSetters{
    public static void main(String[] args) {
        
        Car car = new Car("Charger", "Yellow", 10000);

        car.setColor("Blue");
        car.setPrice(5000);

        System.out.println(car.getColor() + " " + car.getModel() + " " + car.getPrice());

    }
}
