// Name: Asiedu Samuel 
// Student ID: 22468429 
//  Question 3
import java.util.List;

public class PayrollTest {
    public static void main(String[] args) {
        List<Employee> staff = List.of(
            new FullTimeEmployee("Kwame Boateng", "EMP-101", 4200, 950),
            new PartTimeEmployee("Ama Serwaa", "EMP-102", 65, 52),
            new ContractEmployee("Kojo Appiah", "EMP-103", 3500, 800),
            new FullTimeEmployee("Efua Darko", "EMP-104", 5100, 1200)
        );
        Payroll.printReport(staff);
    }
}