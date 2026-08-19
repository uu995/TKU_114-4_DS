abstract class Employee {
    private final String name;

    protected Employee(String name) {
        this.name = name == null || name.isBlank() ? "未命名員工" : name;
    }

    public String getName() {
        return name;
    }

    public abstract double calculatePay();
}

class SalariedEmployee extends Employee {
    private final double monthlySalary;

    public SalariedEmployee(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = Math.max(0, monthlySalary);
    }

    @Override
    public double calculatePay() {
        return monthlySalary;
    }
}

class HourlyEmployee extends Employee {
    private final double hourlyRate;
    private final double hours;

    public HourlyEmployee(String name, double hourlyRate, double hours) {
        super(name);
        this.hourlyRate = Math.max(0, hourlyRate);
        this.hours = Math.max(0, hours);
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hours;
    }
}

class SalesEmployee extends Employee {
    private final double baseSalary;
    private final double sales;
    private final double commissionRate;

    public SalesEmployee(String name, double baseSalary, double sales, double commissionRate) {
        super(name);
        this.baseSalary = Math.max(0, baseSalary);
        this.sales = Math.max(0, sales);
        this.commissionRate = Math.max(0, commissionRate);
    }

    @Override
    public double calculatePay() {
        return baseSalary + sales * commissionRate;
    }
}

public class PayrollPolymorphismSystem {
    public static void main(String[] args) {
        Employee[] employees = {
            new SalariedEmployee("小美", 42000),
            new HourlyEmployee("小傑", 220, 120),
            new SalesEmployee("小安", 30000, 150000, 0.08)
        };

        double totalPay = 0;
        double highestPay = -1;
        Employee highestPaidEmployee = null;

        for (Employee employee : employees) {
            double pay = employee.calculatePay();
            totalPay += pay;

            if (pay > highestPay) {
                highestPay = pay;
                highestPaidEmployee = employee;
            }

            System.out.printf("%s 的薪資：%.0f 元%n", employee.getName(), pay);
        }

        System.out.printf("薪資總額：%.0f 元%n", totalPay);
        System.out.printf("最高薪資：%s（%.0f 元）%n",
                highestPaidEmployee.getName(), highestPay);
    }
}
