import java.util.Scanner;
class NestedIf{
	public static void main(String[]args)
	{
		Scanner sc  = new Scanner(System.in);
		
		System.out.print("Enter your grade in CIE : ");
		Float m1 = sc.nextFloat();
		
		System.out.print("Enter your grade in Sports : ");
		Float m2 = sc.nextFloat();
		
		if (m1>=6)
		{
			if(m2>=7.5)
			{
				System.out.println("Eligible to appear for ESE");
			}
		}
		else
			{System.out.println("NOT Eligible");}
	}
}