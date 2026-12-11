//Write a java program to read the student details id,name, father's name, mother's name, course, percentage through classes and objects.

import java.util.Scanner;
class Stu{
int regd;
String name,Fname,Mname;
String course;
float cgpa;

void display()
{
	System.out.println("Regd : "+regd);
	System.out.println("Name : "+name);
	System.out.println("Father's name : "+Fname);
	System.out.println("Mother's name : "+Mname);
	System.out.println("Course : "+course);
	System.out.println("CGPA : "+cgpa);
}
}

class StuDemo{
	public static void main(String[]args){
		
		Stu s1 = new Stu();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter your regd no:");
		s1.regd = sc.nextInt();
		
		System.out.print("Enter your name:");
		s1.name = sc.next();
		
		System.out.print("Enter your father's name:");
		s1.Fname = sc.next();
		
		System.out.print("Enter your mother's name:");
		s1.Mname = sc.next();
		
		System.out.print("Enter your course:");
		s1.course = sc.next();
		
		System.out.print("Enter your CGPA:");
		s1.cgpa = sc.nextFloat();
		
		s1.display();
		
	}
}