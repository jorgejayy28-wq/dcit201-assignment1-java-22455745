// Name: Bawa Damian Ayinbila | Student ID: 22449896 | Question: Q3 (Polymorphism)
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 3500.00),
            new HourlyEmployee("Kojo Asare", "ST002", 20.00, 170),
            new CommissionEmployee("Abena Owusu", "ST003", 2000.00, 10000.00, 0.05),
            new Intern("Yaw Boateng", "ST004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus (10%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15));

        System.out.println("\nEmployee descriptions:");
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
