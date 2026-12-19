// Name: Asiedu Samuel
//  Student ID: 22468429
//  Question 3
public class ContractEmployee extends Employee {
    private final double projectBonus;

    public ContractEmployee(String name, String id, double baseSalary, double projectBonus) {
        super(name, id, baseSalary);
        this.projectBonus = projectBonus;
    }

    @Override
    public double calculateSalary() { return baseSalary + projectBonus; }

    @Override
    public String getRole() { return "Contract"; }
}