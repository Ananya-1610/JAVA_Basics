import java.util.Scanner;
class SwitchCase{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("1.Monday\n2.Tuesday\n3.Wednesday\n4.Thursday");
		System.out.println("5.Friday\n6.Saturay\n");
		
		System.out.println("Choose any integer (from 1 to 6)");
		
		int ch = sc.nextInt();
		switch(ch)
		{
			case 1:
				System.out.println("Uniform Saree - Maroon");
				break;
			case 2:
				System.out.println("Colour Saree");
				break;
			case 3:
				System.out.println("Uniform Saree - Green");
				break;
			case 4:
				System.out.println("Uniform Saree - White");
				break;
			case 5:
				System.out.println("Colour Saree");
				break;
			case 6:
				System.out.println("Uniform Saree - Blue");
				break;
			default:
				System.out.println("Invalid Choice");
		}
	}
}