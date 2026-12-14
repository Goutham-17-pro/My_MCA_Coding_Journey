
class Student {

    String usn;
    String name;
    int semester;
    double cgpa;

    // 1. Default Constructor
    Student() {
        usn = "Not Assigned";
        name = "Unknown";
        semester = 0;
        cgpa = 0.0;
    }

    // 2. Constructor with USN and Name
    Student(String usn, String name) {
        this.usn = usn;
        this.name = name;
    }

    // 3. Constructor with all details
    Student(String usn, String name, int semester, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.semester = semester;
        this.cgpa = cgpa;
    }

    // Display student details
    void display() {
        System.out.println("USN       : " + usn);
        System.out.println("Name      : " + name);
        System.out.println("Semester  : " + semester);
        System.out.println("CGPA      : " + cgpa);
    }

    // 4. Calculate total marks for 3 subjects
    int calculateResult(int m1, int m2, int m3) {
        return m1 + m2 + m3;
    }

    // 5. Calculate total marks for 5 subjects
    int calculateResult(int m1, int m2, int m3, int m4, int m5) {
        return m1 + m2 + m3 + m4 + m5;
    }

    // 6. Calculate percentage
    double calculateResult(double obtained, double maximum) {
        return (obtained / maximum) * 100;
    }

    // 7. Calculate SGPA
    double calculateResult(double[] gradePoints, int[] credits) {
        double totalPoints = 0;
        int totalCredits = 0;

        for (int i = 0; i < gradePoints.length; i++) {
            totalPoints += gradePoints[i] * credits[i];
            totalCredits += credits[i];
        }

        return totalPoints / totalCredits;
    }
}

public class StudentDemo {

    public static void main(String[] args) {

        // Creating objects using overloaded constructors
        Student s1 = new Student();

        Student s2 = new Student("4JN24MC001", "Rahul");

        Student s3 = new Student("4JN24MC002", "Arun", 2, 8.5);

        System.out.println("----- Student 1 -----");
        s1.display();

        System.out.println("\n----- Student 2 -----");
        s2.display();

        System.out.println("\n----- Student 3 -----");
        s3.display();

        // Calculate total for 3 subjects
        int total3 = s3.calculateResult(80, 85, 90);
        System.out.println("\nTotal marks (3 subjects): " + total3);

        // Calculate total for 5 subjects
        int total5 = s3.calculateResult(80, 85, 90, 75, 95);
        System.out.println("Total marks (5 subjects): " + total5);

        // Calculate percentage
        double percentage = s3.calculateResult(425, 500);
        System.out.println("Percentage: " + percentage + "%");

        // Calculate SGPA
        double[] gradePoints = {9, 8, 10, 7, 9};
        int[] credits = {4, 3, 3, 2, 3};

        double sgpa = s3.calculateResult(gradePoints, credits);

        System.out.println("SGPA: " + sgpa);
    }
}
