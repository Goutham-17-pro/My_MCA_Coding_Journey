public class Emp {

    int empid;
    String empname;

     Emp(int empid,String empname) {
        this.empid=empid;
        this.empname=empname;
    }

    abstract double calculateSalary();

    void displaythedetails()
    {
        System.out.println("Employee ID :"+empid);
        System.err.println("Employee Name:"+empname);
        System.out.println("Salary :"+calculateSalary());
        System.err.println("-----------------------");
    }

}

class permenetEmployee extends Emp{

    double basicsalary;
    double hra;
    double da;

    permenetEmployee(int empid,String empname,double  basicsalary,double hra,double da){
        super(empid,empname);
        this.basicsalary = basicsalary;
        this.hra = hra;
        this.da = da;
    }

    double caluclateSalary()
    {
        return basicsalary + hra + da;
    }

}


class ContractEmployee extends Employee {
    double hourlyRate;
    int hoursWorked;

    ContractEmployee(int id, String name,double hourlyRate, int hoursWorked) {
        super(id, name);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    
    double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}

public class EmployeePayeollSystem
{
    public static void main(String[] args) {

        Emp e1 = new permenetEmployee(101, "Abhi",40000, 3000 ,10000);
        
        Emp e2 = new ContractEmployee(102,);

        System.out.println("PARAMENT Employee");
        e1.displaythedetails();

    }
}
