// Name: Asiedu Samuel
//  Student ID:22468429
//  Question 2
public class Motorcycle extends Vehicle {
    private final int engineCC;

    public Motorcycle(String brand, String model, int year, double dailyRate, int engineCC) {
        super(brand, model, year, dailyRate);
        this.engineCC = engineCC;
    }

    @Override
    public double calculateRentalCost(int days) {
        double base = super.calculateRentalCost(days);
        return days >= 7 ? base * 0.85 : base;
    }

    @Override
    public String toString() { return super.toString() + " | Moto (" + engineCC + "cc)"; }
}