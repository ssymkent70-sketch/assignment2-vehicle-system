
public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle moto = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2018, 18.5, 3);
        Driver d1 = new Driver("Aidar", "KZ12345");
        Driver d2 = new Driver("Dana", "KZ67890");
        car.setDriver(d1);
        moto.setDriver(d2);
        truck.setDriver(d1);
        Vehicle[] vehicles = {car, moto, truck};
        for (int i = 0; i < vehicles.length; i++) {
            vehicles[i].startEngine();
            vehicles[i].displayInfo();
            vehicles[i].stopEngine();
            vehicles[i].displayDriver();
            System.out.println();
        }
    }
}