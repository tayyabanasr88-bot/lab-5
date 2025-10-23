// Employee abstract class
abstract class Employee {
    protected double basePay;
    protected int hoursWorked;

    public Employee(double basePay, int hoursWorked) {
        this.basePay = basePay;
        this.hoursWorked = hoursWorked;
    }

    public abstract double calculateSalary();
}

// FullTimeEmployee subclass
class FullTimeEmployee extends Employee {
    public FullTimeEmployee(double basePay, int hoursWorked) {
        super(basePay, hoursWorked);
    }

    @Override
    public double calculateSalary() {
        return basePay;
    }
}

// PartTimeEmployee subclass
class PartTimeEmployee extends Employee {
    public PartTimeEmployee(double basePay, int hoursWorked) {
        super(basePay, hoursWorked);
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * (basePay / 160);
    }
}

// ContractEmployee subclass (new employee type)
class ContractEmployee extends Employee {
    public ContractEmployee(double basePay, int hoursWorked) {
        super(basePay, hoursWorked);
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * (basePay / 120);
    }
}

// Payroll class
class Payroll {
    public double processSalary(Employee employee) {
        return employee.calculateSalary();
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Payroll payroll = new Payroll();

        Employee fullTimeEmployee = new FullTimeEmployee(50000, 160);
        System.out.println("Full-time employee salary: " + payroll.processSalary(fullTimeEmployee));

        Employee partTimeEmployee = new PartTimeEmployee(30000, 80);
        System.out.println("Part-time employee salary: " + payroll.processSalary(partTimeEmployee));

        Employee contractEmployee = new ContractEmployee(40000, 100);
        System.out.println("Contract employee salary: " + payroll.processSalary(contractEmployee));
    }
}