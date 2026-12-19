// Name: Asiedu Samuel
//  Student ID:22468429
//  Question 2
public class ElectricCar extends Car {
    private final int batteryCapacityKWh;

    public ElectricCar(String brand, String model, int year, double dailyRate, int numDoors, boolean hasAC, int batteryCapacityKWh) {
        super(brand, model, year, dailyRate, numDoors, hasAC);
        this.batteryCapacityKWh = batteryCapacityKWh;
    }

    @Override
    public double calculateRentalCost(int days) { return super.calculateRentalCost(days) * 0.90; }

    @Override
    public String toString() { return super.toString() + " | EV (" + batteryCapacityKWh + "kWh)"; }
}