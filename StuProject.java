/*
1. Accept details from user
2. Store and display the details of atleast 20 students
3. Create atleast 3 courses
4. Use constructors to initialize the objects
5. Calculate student's grade using if else
6. Use switch case for the menu
7. Use loops to display and search student's records
8. Use static to count students
9. Implement any two types of access specifierrs
10. Implement abstract and final
11. Write the program using seperate and methods*/

import java.util.Scanner();
abstract class Person{
	public int age;
	protected String name;
	static college = "SSSIHL";
	
	Person(String name,int age){
		this.name = name;
		this.age = age;
	}
	abstract void display();
}
class Student extends Person{
	private int regd;
	int marks;
	String course;
	static count = 0;
	Student(int regd,String course,int marks){
		this.regd = regd;
		this.course = course;
		this.marks = marks;
	}
	
	void display(){
		System.out.println("")
	}
}
class StuProject{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in)
		System.out.print("Enter no of students : ");
		int n = sc.nextInt();
		for(int i=0;i<n;i++){
			System.out.print("Enter the regd no : ");
			int regd = sc.nextInt();
			
			System.out.print("Enter your name : ");
			String name = sc.next();
			
			System.out.print("Enter your marks in Course 1 : ");
			Float c1 = sc.nextFloat();
		}
	}
}

/*

// Student class inherits Person
class Student extends Person {

    private int regdNo;
    private String course;
    private float marks;
    private String grade;

    // static variable to count students
    static int studentCount = 0;

    // Constructor
    Student(int regdNo, String name, int age, String course, float marks) {
        super(name, age);
        this.regdNo = regdNo;
        this.course = course;
        this.marks = marks;

        calculateGrade();
        studentCount++;
    }

    // Calculate grade using if-else
    void calculateGrade() {

        if (marks >= 90)
            grade = "A+";
        else if (marks >= 80)
            grade = "A";
        else if (marks >= 70)
            grade = "B";
        else if (marks >= 60)
            grade = "C";
        else if (marks >= 50)
            grade = "D";
        else
            grade = "F";
    }

    // Implementing abstract method
    void displayBasicDetails() {
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
    }

    // final method
    final void displayStudent() {

        System.out.println("\n----------------------------");
        System.out.println("Registration No : " + regdNo);
        System.out.println("Name            : " + name);
        System.out.println("Age             : " + age);
        System.out.println("Course          : " + course);
        System.out.println("Marks           : " + marks);
        System.out.println("Grade           : " + grade);
        System.out.println("----------------------------");
    }

    // Getter for searching
    public int getRegdNo() {
        return regdNo;
    }

    public String getName() {
        return name;
    }
}


// Main class
public class StudentManagement {

    static Scanner sc = new Scanner(System.in);

    // Array to store at least 20 students
    static Student students[] = new Student[20];

    // Number of students currently stored
    static int count = 0;


    // Method to display courses
    static void displayCourses() {

        System.out.println("\nAvailable Courses");
        System.out.println("1. Computer Science");
        System.out.println("2. Data Science");
        System.out.println("3. Cyber Security");
    }


    // Method to get course name
    static String getCourse(int choice) {

        switch (choice) {

            case 1:
                return "Computer Science";

            case 2:
                return "Data Science";

            case 3:
                return "Cyber Security";

            default:
                return "Invalid Course";
        }
    }


    // Method to add student
    static void addStudent() {

        if (count >= students.length) {
            System.out.println("Student limit reached!");
            return;
        }

        System.out.println("\n===== Add Student =====");

        System.out.print("Enter Registration No : ");
        int regd = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Age : ");
        int age = sc.nextInt();

        displayCourses();

        System.out.print("Choose Course : ");
        int courseChoice = sc.nextInt();

        String course = getCourse(courseChoice);

        if (course.equals("Invalid Course")) {
            System.out.println("Invalid Course!");
            return;
        }

        System.out.print("Enter Marks : ");
        float marks = sc.nextFloat();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid Marks!");
            return;
        }

        students[count] =
            new Student(regd, name, age, course, marks);

        count++;

        System.out.println("Student added successfully!");
    }


    // Method to display all students
    static void displayStudents() {

        if (count == 0) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n===== Student Records =====");

        for (int i = 0; i < count; i++) {
            students[i].displayStudent();
        }
    }


    // Method to search student
    static void searchStudent() {

        if (count == 0) {
            System.out.println("No student records available.");
            return;
        }

        System.out.print("\nEnter Registration No to search : ");
        int regd = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (students[i].getRegdNo() == regd) {

                students[i].displayStudent();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }


    // Method to display number of students
    static void displayStudentCount() {

        System.out.println(
            "\nTotal Students : " + Student.studentCount
        );
    }


    // Main menu
    static void menu() {

        while (true) {

            System.out.println("\n========== STUDENT MANAGEMENT ==========");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Display Courses");
            System.out.println("5. Student Count");
            System.out.println("6. Exit");

            System.out.print("Enter your choice : ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    displayCourses();
                    break;

                case 5:
                    displayStudentCount();
                    break;

                case 6:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }


    public static void main(String[] args) {

        menu();
    }
}

*/