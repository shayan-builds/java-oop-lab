
abstract class Employee {

    protected int id;
    protected String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: Rs." + calculateSalary());
    }
}

class FullTimeEmployee extends Employee {

    private double basicSalary;
    private double bonus;

    FullTimeEmployee(int id, String name, double basicSalary, double bonus) {
        super(id, name);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    double calculateSalary() {
        return basicSalary + bonus;
    }
}

class PartTimeEmployee extends Employee {

    private int hoursWorked;
    private double hourlyRate;

    PartTimeEmployee(int id, String name, int hoursWorked, double hourlyRate) {
        super(id, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

class ContractEmployee extends Employee {

    private double contractAmount;

    ContractEmployee(int id, String name, double contractAmount) {
        super(id, name);
        this.contractAmount = contractAmount;
    }

    double calculateSalary() {
        return contractAmount;
    }
}

public class PayrollAbstractDemo {

    public static void main(String[] args) {

        Employee[] employees = {
            new FullTimeEmployee(101, "Shayan", 40000, 5000),
            new PartTimeEmployee(102, "Rahul", 80, 300),
            new ContractEmployee(103, "Aman", 25000)
        };

        for (Employee emp : employees) {
            emp.displayDetails();
            System.out.println("----------------------");
        }
    }
}
