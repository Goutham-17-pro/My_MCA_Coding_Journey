
import java.util.Scanner;

class Student1 {

    String usn, name;
    int semester;
    double cgpa;

    Scanner sc = new Scanner(System.in);

   
    void read() {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Semester: ");
        semester = sc.nextInt();

        System.out.print("Enter CGPA: ");
        cgpa = sc.nextDouble();
        sc.nextLine();
    }

   
    void display() {
        System.out.println("\nUSN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Semester: " + semester);
        System.out.println("CGPA: " + cgpa);
    }

    void update()

    {
        System.out.println("update the CGPA"+cgpa);


    }
}

class St1
{
    public static void main(String[] args) {
        
        Student1 ss =new Student1()
    }
}