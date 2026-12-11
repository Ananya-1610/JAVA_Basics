import java.util.Scanner;
class Student{
	String name;
	int regd;
	float cgpa;
	String course;
	Student(int r,String n,String c,float p){
		regd = r;
		name = n;
		course = c;
		cgpa = p;
	}
	void display(){
		System.out.println("~~~~~STUDENT DETAILS~~~~~");
		System.out.println("Regd : "+regd);
		System.out.println("Name : "+name);
		System.out.println("Course : "+course);
		System.out.println("CGPA : "+cgpa);
	}
}
public class StuRecord{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter your regd no : ");
		int roll = sc.nextInt();
		
		System.out.print("Enter your name : ");
		String Name = sc.next();
		
		System.out.print("Enter your course : ");
		String crse = sc.next();
		
		System.out.print("Enter your cgpa : ");
		Float marks = sc.nextFloat();
		
		Student d = new Student(roll,Name,crse,marks);
		d.display();
	}
}