public class St {
    String usn;
    String name;
    int semester;
    double cgpa;


    St(){
        usn = "Not Available";
        name = "Unknown";
        semester = 0;
        cgpa = 0.0;
    }

    St(String usn, String name) {
        this.usn = usn;
        this.name = name;
      
    }

    St(String usn, String name, int semester, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.semester = semester;
        this.cgpa = cgpa;
    }


        void display() {
            System.out.println("USN       : " + usn);
            System.out.println("Name      : " + name);
            System.out.println("Semester  : " + semester);
            System.out.println("CGPA      : " + cgpa);
        }


        int calculateResult(int m1, int m2, int m3) {
            return m1 + m2 + m3 ;
        }

        int calculateResult(int m1, int m2, int m3, int m4, int m5) {
            return m1+m2+m3+m4+m5 ;
        }


        double calculateResult(double obtained, double maximum) {
            return (obtained / maximum) * 100;
        } 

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

class studentManagement{
    public static void main(String args[]) {

        St s1 = new St();
        St s2 = new St("1MS20CS001", "Alice");
        St s3 = new St("1MS20CS002", "Bob", 1, 8.5);

        System.out.println("----- Student 1 -----");
        s1.display();

        System.out.println("\n----- Student 2 -----");
        s2.display();           

        System.out.println("\n----- Student 3 -----");
        s3.display();

        int totalMarks3Subjects = s3.calculateResult(85, 90, 78);
        System.out.println("\nTotal Marks for 3 subjects: " + totalMarks3Subjects);

        int totalMarks5Subjects = s3.calculateResult(85, 90, 78, 88, 92);
        System.out.println("Total Marks for 5 subjects: " + totalMarks5Subjects);

        double percentage = s3.calculateResult(450, 500);
        System.out.println("Percentage: " + percentage + "%");


        double[] gradePoints = {8.5, 9.0, 7.8};
        int[] credits = {3, 4, 3};
        double cgpa = s3.calculateResult(gradePoints, credits);
        System.out.println("CGPA: " + cgpa);

            
    }
}

