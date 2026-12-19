// Name: Asiedu Samuel
//  Student ID:22468429
//  Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Car("Toyota", "Corolla", 2023, 380, 4, true),
            new Motorcycle("Haojue", "Lucky", 2024, 140, 150),
            new Truck("DAF", "XF", 2022, 920, 12.0),
            new ElectricCar("BYD", "Atto 3", 2025, 460, 4, true, 60)
        };

        for (Vehicle v : fleet) {
            System.out.printf("%s -> 3d: GHS %.2f, 8d: GHS %.2f%n",
                v, v.calculateRentalCost(3), v.calculateRentalCost(8));
        }

        Car c = (Car) fleet[0];
        System.out.println("Direct Car check: " + c.getVehicleInfo());
    }
}