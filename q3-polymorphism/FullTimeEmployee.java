// Name: Asiedu Samuel
//  Student ID: 22468429
//  Question 3
public class FullTimeEmployee extends Employee {
    private final double housingAllowance;

    public FullTimeEmployee(String name, String id, double baseSalary, double housingAllowance) {
        super(name, id, baseSalary);
        this.housingAllowance = housingAllowance;
    }

    @Override
    public double calculateSalary() { return baseSalary + housingAllowance; }

    @Override
    public String getRole() { return "Full-Time"; }
}