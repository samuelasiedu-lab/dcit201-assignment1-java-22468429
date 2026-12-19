// Name: Asiedu Samuel
//  Student ID: 22468429
//  Question 3
public class Employee {
    protected String name;
    protected String id;
    protected double baseSalary;

    public Employee(String name, String id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    public double calculateSalary() { return baseSalary; }
    public String getRole() { return "Employee"; }

    @Override
    public String toString() {
        return String.format("%s [%s] (%s): GHS %.2f", name, id, getRole(), calculateSalary());
    }
}