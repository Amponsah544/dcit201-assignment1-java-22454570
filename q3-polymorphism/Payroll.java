// Name: Amponsah Dennis
// Student ID: 22454570
// Question: Q4 - Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return "Hours worked: " + hourly.getHoursWorked();

        } else if (e instanceof CommissionEmployee commission) {
            return "Sales total: GHS " + commission.getSalesTotal();

        } else if (e instanceof Intern) {
            return "Fixed stipend: GHS 1200.00";

        } else {
            return "Salaried employee";
        }
    }
}