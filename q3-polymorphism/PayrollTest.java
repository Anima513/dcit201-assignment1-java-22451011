// Name: Sarpong Ernestina
// Student ID: 22451011
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Owusu", "S001", 4000),
            new HourlyEmployee("Yaw Darko", "H002", 20, 170),
            new CommissionEmployee("Efua Sam", "C003", 1500, 20000, 0.05),
            new Intern("Kojo Antwi", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("Total payroll: GHS " + Payroll.totalPayroll(staff));
        System.out.println("Bonus (10%): GHS " + Payroll.calculateBonus(staff[0]));
        System.out.println("Bonus (15%): GHS " + Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
