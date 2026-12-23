public class Motorcycle extends Vehicle {
    private boolean hasSidecar;
    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }
    void startEngine() {
        System.out.println(brand+' ');
    }
    void stopEngine() {
        System.out.println(brand+' '+hasSidecar);
    }
}
