// Name: Asiedu Samuel
// Student ID: 22468429 
//  Question 3
import java.util.List;

public class Payroll {
    public static double totalPayroll(List<Employee> staff) {
        double sum = 0;
        for (Employee e : staff) sum += e.calculateSalary();
        return sum;
    }

    public static void printReport(List<Employee> staff) {
        for (Employee e : staff) System.out.println(e);
        System.out.printf("Total Payroll: GHS %.2f%n", totalPayroll(staff));
    }
}