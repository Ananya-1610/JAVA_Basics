import java.util.Scanner;
class Palindrome{
	public static void main(String[]args)
	{
		int rem,rev = 0;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter an integer: ");
		int a = sc.nextInt();
		int temp = a;
		
		while(a!=0)
		{
			rem = a%10;
			rev =  (rev*10)+rem;
			a = a/10;
		}
		if(rev == temp)
		{
			System.out.println(temp+" is an PALINDROME number.");
		}
		else
		{
			System.out.println(temp+" is not an PALINDROME number.");
			
		}
	}
}