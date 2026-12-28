package lessons.l50_polymorphism;

public class L50_Polymorphism{
    public static void main(String[] args) {
        
        Car car = new Car();
        Bike bike = new Bike();
        Boat boat = new Boat();

        Vehicle[] vehicles = {car, bike, boat};

        for(Vehicle vehicle : vehicles){
            vehicle.go();
        }

    }
}
