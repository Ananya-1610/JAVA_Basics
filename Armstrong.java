import java.util.Scanner;
class While{
	public static void main(String[]args)
	{
		int rem,sum = 0;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a 4 digit integer: ");
		int a = sc.nextInt();
		int temp = a;
		
		while(a!=0)
		{
			rem = a%10;
			sum =  sum + (rem*rem*rem*rem);
			a = a/10;
		}
		if(sum == temp)
		{
			System.out.println(temp+" is an ARMSTRONG number.");
		}
		else
		{
			System.out.println(temp+" is not an ARMSTRONG number.");
			
		}
	}
}