import java.util.Scanner;
public class Student4{

    String usn;
    String name;
    int semester;
    double cgpa;
    Scanner sc = new Scanner(System.in);
    void readDetails()
    {
        System.out.println("enter usn");
        usn = sc.nextLine();
        System.out.println("enter student name :");
        name = sc.nextLine();
        System.out.println("enter semester : ");
        semester = sc.nextInt();
        System.out.println("enter CGPA");
        cgpa = sc.nextDouble();
    } 
    
    void display()
    {
        System.out.println("\n----student details ------");
        System.out.println("USN :"+usn);
        System.out.println("NAME :"+name);
        System.out.println("SEMESTER :"+semester);
        System.out.println("CGPA :"+cgpa);
    }
    void updateDetails()
    {
        System.out.println("\n update student details:");
        System.out.println("enter new semester : ");
        semester = sc.nextInt();
        System.out.println("enter new CGPA");
        cgpa = sc.nextDouble();
        System.out.println("details updated successfully");
    }
}

class StudentManagementSystem
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        Student4 s1 = new Student4();
        Student4 s2 = new Student4();

        System.out.println("enter details of student 1");
        s1.readDetails();
        System.out.println("enter details of student 2");
        s2.readDetails();
        System.out.println("\n ------Student Records------");
        s1.display();
        s2.display();

        System.out.println("\n update details of student 1");
        s1.updateDetails();
        System.out.println("\n -----updated Student Records---- ");
        s1.display();

        System.out.println(" student management system closed");
        sc.close();
    }
}