public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota Camry", 2022, 4, "Hybrid");
        Motorcycle motorcycle = new Motorcycle("Yamaha MT-07", 2023, false);
        Truck truck = new Truck("Volvo FH16", 2021, 25.0, 4);
        Driver sharedDriver = new Driver("Alihan Serik", "KZ-884210");
        Driver motoDriver = new Driver("Dana Nur", "KZ-319044");

        car.setDriver(sharedDriver);
        truck.setDriver(sharedDriver);
        motorcycle.setDriver(motoDriver);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            if (vehicle == null) {
                continue;
            }
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();

            Driver driver = vehicle.getDriver();
            if (driver != null) {
                driver.displayDriverInfo();
            } else {
                System.out.println("Driver: unassigned");
            }
            System.out.println("------------------------------");
        }
    }
}