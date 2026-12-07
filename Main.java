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

    
    void update() {
        Usn=
        if(usn==usn){
            System.out.println("enter a ");
            System.out.print("Enter New CGPA: ");
            cgpa = sc.nextDouble();
            sc.nextLine();
        

        }
        

         
    }
}

public class Main {
    public static void main(String[] args) {


        Student1 s1 = new Student1();
        Student1 s2 = new Student1();

        System.out.println("Enter First Student Details");
        s1.read();

         System.out.println("Enter Second Student Details");
        s2.read();

       
        
        System.out.println("\nFirst Student Details");
        s1.display();

        
        System.out.println("\n Second  Student Details");
        s2.display();


    
        System.out.println("\nUpdate First Student");
        s1.update();

        System.out.println("\nUpdate second Student");
        s2.update();

        System.out.println("\nUpdated Student Details");
        s1.display();

        System.out.println("\nUpdated Student Details");
        s2.display();


    }
}