import java.util.Scanner;

public class ReadDouble{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the salary: ");
		double salary = sc.nextDouble();
		System.out.println("Salary = "+salary);
	}
}