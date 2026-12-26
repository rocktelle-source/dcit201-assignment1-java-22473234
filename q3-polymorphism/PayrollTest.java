// Name: Chantelle Rockson | Student ID: 22473234 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akua Mensah", "STF-001", 4500.0),
            new HourlyEmployee("Kofi Boateng", "STF-002", 35.0, 175.0),
            new CommissionEmployee("Efua Owusu", "STF-003", 2000.0, 15000.0, 0.08),
            new Intern("Yaw Agyeman", "STF-004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee sample = staff[2];
        System.out.printf("Bonus (10%%) for %s: GHS %.2f%n", sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n", sample.getName(), Payroll.calculateBonus(sample, 15.0));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
