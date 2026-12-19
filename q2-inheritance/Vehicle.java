// Name: Asiedu Samuel
//  Student ID:22468429
//  Question 2
public class Vehicle {
    protected String brand;
    protected String model;
    protected int year;
    protected double dailyRate;

    public Vehicle(String brand, String model, int year, double dailyRate) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.dailyRate = dailyRate;
    }

    public double calculateRentalCost(int days) { return dailyRate * days; }
    public final String getVehicleInfo() { return year + " " + brand + " " + model; }
    public double getDailyRate() { return dailyRate; }

    @Override
    public String toString() {
        return String.format("%s | GHS %.2f/day", getVehicleInfo(), dailyRate);
    }
}