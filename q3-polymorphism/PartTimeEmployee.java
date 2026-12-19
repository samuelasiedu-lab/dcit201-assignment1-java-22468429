// Name: Asiedu Samuel
//  Student ID: 22468429
//  Question 3
public class PartTimeEmployee extends Employee {
    private final double hourlyRate;
    private final int hoursWorked;

    public PartTimeEmployee(String name, String id, double hourlyRate, int hoursWorked) {
        super(name, id, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() { return hourlyRate * hoursWorked; }

    @Override
    public String getRole() { return "Part-Time"; }
}