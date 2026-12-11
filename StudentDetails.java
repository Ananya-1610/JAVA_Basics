import java.util.Scanner;
public class StudentDetails{
	public static void main(String[]args){
	Scanner sc = new Scanner(System.in);
	
	System.out.print("Enter Regd.No : ");
	int regd = sc.nextInt();
	
	System.out.print("Enter the Name : ");
	String name = sc.next();
	
	System.out.print("Enter the Grade: ");
	char grade = sc.next().charAt(0);
	
	System.out.print("Enter the Marks: ");
	float marks = sc.nextFloat();
	
	System.out.println("Student Details");
	System.out.println("Regd No :"+regd);
	System.out.println("Name : "+name);
	System.out.println("Grade : "+grade);
	System.out.println("Marks : "+marks);
	}
}