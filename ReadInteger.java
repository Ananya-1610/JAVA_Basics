import java.util.Scanner;

public class ReadInteger{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the age: ");
		int age = sc.nextInt();
		System.out.println("Age = "+age);
	}
}