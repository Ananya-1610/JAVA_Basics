class Student{
	private String name;
	int roll;
	protected float marks;
	public String college;
	
	Student(String n, int r, float gpa, String clg){
		this.name = n;
		this.roll = r;
		this.marks = gpa;
		this.college = clg;
	}
	
	void displayName(){
		System.out.println("Name : "+name);
	}
}
public class Classmate
{
	public static void main(String[]args){
		Student s1 = new Student("Vahidha",12,89.6f,"AIIMS,Delhi");
		System.out.println("Private\n"+displayName());
		System.out.println("Default\nRoll No : ",s1.roll);
		System.out.println("Protected\nMarks : ",s1.marks);
		System.out.println("Public\nCollege : ",s1.college);
		
		
	}
}