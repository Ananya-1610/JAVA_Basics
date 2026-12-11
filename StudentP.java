import java.util.Scanner;

class Student {
    int regd;
    String name;
    float marks;
    String status;
    String grade;

    // Static variables for overall statistics
    static int absent = 0, pass = 0, fail = 0;
    static float total = 0;
    static float max = 0;

    void getDetails(Scanner sc) {
        System.out.print("Enter Registration Number: ");
        regd = sc.nextInt();
        sc.nextLine(); // Consume newline

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Marks (-1 for Absent): ");
        marks = sc.nextFloat();
    }

    void Analysis() {

        // Invalid marks
        if (marks > 100 || marks < -1) {
            System.out.println("Invalid Marks Entered!");
            status = "Invalid";
            grade = "-";
            return;
        }

        // Absent
        if (marks == -1) {
            status = "Absent";
            grade = "-";
            absent++;
            return;
        }

        // Pass / Fail
        if (marks >= 35) {
            status = "Pass";
            pass++;
        } else {
            status = "Fail";
            fail++;
        }

        // Total & Highest
        total += marks;

        if (marks > max)
            max = marks;

        // Grade
        if (marks >= 93)
            grade = "A+";
        else if (marks >= 83)
            grade = "A";
        else if (marks >= 73)
            grade = "B";
        else if (marks >= 63)
            grade = "C";
        else if (marks >= 35)
            grade = "D";
        else
            grade = "F";
    }

    void Display() {
        System.out.println("-----------------------------");
        System.out.println("REGD   : " + regd);
        System.out.println("NAME   : " + name);
        System.out.println("MARKS  : " + marks);
        System.out.println("GRADE  : " + grade);
        System.out.println("STATUS : " + status);
    }

    static void Show() {
        System.out.println("\n========== SUMMARY ==========");
        System.out.println("Students Passed : " + pass);
        System.out.println("Students Failed : " + fail);
        System.out.println("Students Absent : " + absent);
        System.out.println("Highest Score   : " + max);

        int appeared = pass + fail;

        if (appeared > 0)
            System.out.println("Average Score   : " + (total / appeared));
        else
            System.out.println("Average Score   : 0");
    }
}

public class StudentP {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student s[] = new Student[15];

        // Input
        for (int i = 0; i < 15; i++) {
            System.out.println("\nEnter Details of Student " + (i + 1));

            s[i] = new Student();
            s[i].getDetails(sc);
            s[i].Analysis();
        }

        // Display individual details
        System.out.println("\n========== STUDENT DETAILS ==========");

        for (int i = 0; i < 15; i++) {
            s[i].Display();
        }

        // Display summary
        Student.Show();

        sc.close();
    }
}