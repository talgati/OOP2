public abstract class Vehicle {
    private String brand;
    private int year;
    private Driver driver;

    Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // every child must write these two
    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year);
    }

    protected String getBrand() { return brand; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
}