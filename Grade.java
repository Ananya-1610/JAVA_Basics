import java.util.Scanner;
class Grade{
	public static void main(String[]args)
	{
		Scanner sc  = new Scanner(System.in);
		System.out.print("Enter your grade : ");
		float mark = sc.nextFloat();
		
		if (mark >= 90)
			{System.out.println("Grade A");}
		if (mark >= 75)
			{System.out.println("Grade B");}
		if (mark >= 50)
			{System.out.println("Grade C");}
		else
			{System.out.println("**FAILS**");}
	}
}