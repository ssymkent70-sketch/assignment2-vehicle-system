public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;
    public Vehicle(String brand,int year) {
        this.brand=brand;
        this.year=year;
    }
    abstract void startEngine();
    abstract void stopEngine();
    void displayInfo(){
        System.out.println(brand+' '+year);
    }
    public void setDriver(Driver driver) {
        this.driver=driver;
    }
    void displayDriver() {
        if (driver!=null){
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver");
        }
    }
}
