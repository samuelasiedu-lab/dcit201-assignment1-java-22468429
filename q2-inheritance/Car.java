// Name: Asiedu Samuel
//  Student ID:22468429
//  Question 2
public class Car extends Vehicle {
    private final int numDoors;
    private final boolean hasAC;

    public Car(String brand, String model, int year, double dailyRate, int numDoors, boolean hasAC) {
        super(brand, model, year, dailyRate);
        this.numDoors = numDoors;
        this.hasAC = hasAC;
    }

    @Override
    public double calculateRentalCost(int days) {
        return super.calculateRentalCost(days) + (hasAC ? 45.0 * days : 0.0);
    }

    @Override
    public String toString() { return super.toString() + " | Car (" + numDoors + " doors)"; }
}