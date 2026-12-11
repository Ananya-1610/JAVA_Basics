import java.util.Scanner;

public class ReadCharacter{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Grade: ");
		//String grade = sc.next();
		String grade = sc.nextLine();
		//char grade = sc.next().charAt(0);
		System.out.println("Grade = "+grade);
	}
}