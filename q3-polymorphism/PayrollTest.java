// Name: Amponsah Dennis
// Student ID: 22454570
// Question: Q4 - Polymorphism

public class PayrollTest {
    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Kwame Mensah", "UG001", 5000),
            new HourlyEmployee("Ama Boateng", "UG002", 20, 180),
            new CommissionEmployee("Kofi Asare", "UG003", 3000, 10000, 0.10),
            new Intern("Akosua Owusu", "UG004")
        };

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println(Payroll.describe(e));
            System.out.println("-----------------------");
        }

        System.out.println("Total Payroll: GHS " +
                Payroll.totalPayroll(staff));

        System.out.println("Default Bonus: GHS " +
                Payroll.calculateBonus(staff[0]));

        System.out.println("15% Bonus: GHS " +
                Payroll.calculateBonus(staff[0], 15));
    }
}