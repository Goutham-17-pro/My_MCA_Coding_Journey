
abstract class Employee {
    int empId;
    String name;

    Employee(int empId, String name) {
        this.empId = empId;
        this.name = name;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: Rs. " + calculateSalary());
    }
}

class PermanentEmployee extends Employee {
    double basicSalary;
    double bonus;

    PermanentEmployee(int id, String name,
                      double basicSalary, double bonus) {
        super(id, name);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return basicSalary + bonus;
    }
}

class ContractEmployee extends Employee {
    double hourlyRate;
    int hoursWorked;

    ContractEmployee(int id, String name,
                     double hourlyRate, int hoursWorked) {
        super(id, name);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}

public class EmployeePayroll {
    public static void main(String[] args) {

        Employee e1 = new PermanentEmployee(
            101, "Rahul", 30000, 5000
        );

        Employee e2 = new ContractEmployee(
            102, "Amit", 500, 80
        );

        System.out.println("=== Permanent Employee ===");
        e1.displayDetails();

        System.out.println("\n=== Contract Employee ===");
        e2.displayDetails();
    }
}
