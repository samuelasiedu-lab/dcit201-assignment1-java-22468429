// Name: Asiedu Samuel
//  Student ID:22468429
//  Question 2
public class Truck extends Vehicle {
    private final double cargoCapacityTons;

    public Truck(String brand, String model, int year, double dailyRate, double cargoCapacityTons) {
        super(brand, model, year, dailyRate);
        this.cargoCapacityTons = cargoCapacityTons;
    }

    @Override
    public double calculateRentalCost(int days) {
        return super.calculateRentalCost(days) + (cargoCapacityTons * 85.0 * days);
    }

    @Override
    public String toString() { return super.toString() + " | Truck (" + cargoCapacityTons + "t)"; }
}