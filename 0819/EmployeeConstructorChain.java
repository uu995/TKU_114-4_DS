abstract class EmployeeBase {
    protected final String id, name;
    protected EmployeeBase(String id, String name) {
        this.id = id; this.name = name;
        System.out.println("EmployeeBase constructor");
    }
    public abstract double calculatePay();
}
class FullTimeEmployee extends EmployeeBase {
    private final double monthlySalary;
    FullTimeEmployee(String id, String name, double monthlySalary) {
        super(id, name); this.monthlySalary = Math.max(0, monthlySalary);
        System.out.println("FullTimeEmployee constructor");
    }
    @Override public double calculatePay() { return monthlySalary; }
}
class PartTimeEmployee extends EmployeeBase {
    private final double hourlyRate, hours;
    PartTimeEmployee(String id, String name, double hourlyRate, double hours) {
        super(id, name); this.hourlyRate = Math.max(0, hourlyRate); this.hours = Math.max(0, hours);
        System.out.println("PartTimeEmployee constructor");
    }
    @Override public double calculatePay() { return hourlyRate * hours; }
}
public class EmployeeConstructorChain {
    public static void main(String[] args) {
        System.out.println("FullTime 實際順序：EmployeeBase -> FullTimeEmployee");
        EmployeeBase fullTime = new FullTimeEmployee("F01", "王小明", 45000);
        System.out.println("PartTime 實際順序：EmployeeBase -> PartTimeEmployee");
        EmployeeBase partTime = new PartTimeEmployee("P01", "李小華", -200, 20);
        System.out.printf("%s 薪資：%.0f%n%s 薪資：%.0f%n", fullTime.name, fullTime.calculatePay(), partTime.name, partTime.calculatePay());
    }
}
