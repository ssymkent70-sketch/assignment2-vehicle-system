public class Car extends Vehicle {
    private int doors;
    private String fuelType;
    public Car(String brand,int year,int doors,String fuelType) {
        super(brand,year);
        this.doors=doors;
        this.fuelType=fuelType;
    }
    void startEngine(){
        System.out.println(brand+' '+fuelType);
    }
    void stopEngine() {
        System.out.println(brand+' '+doors);
    }
}
