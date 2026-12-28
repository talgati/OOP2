public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle moto = new Motorcycle("Yamaha", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 18.5, 3);

        Driver ali = new Driver("Ali", "KZ12345");
        Driver dana = new Driver("Dana", "KZ67890");

        car.setDriver(ali);
        moto.setDriver(ali);      // same driver, two vehicles
        truck.setDriver(dana);

        Vehicle[] vehicles = {car, moto, truck};

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();

            if (v.getDriver() != null) {
                v.getDriver().displayDriverInfo();
            } else {
                System.out.println("No driver");
            }
            System.out.println();
        }
    }
}
