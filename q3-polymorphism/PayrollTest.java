// Name: Emmanuel Duah | Student ID: 22441053 | Question: Q3 (Polymorphism Test)

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Mensah", "STF-001", 4500.00),
            new HourlyEmployee("Kofi Boateng", "STF-002", 30.00, 175.0),
            new CommissionEmployee("Yaw Appiah", "STF-003", 2000.00, 15000.00, 0.08),
            new Intern("Esi Owusu", "STF-004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n%n", Payroll.totalPayroll(staff));

        Employee sample = staff[2];
        System.out.printf("Bonus (default 10%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n%n",
                sample.getName(), Payroll.calculateBonus(sample, 15.0));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}