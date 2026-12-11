import java.util.Scanner;
class Avg{
public static void main(String[]args)
{
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter an integer: ");
	int a = sc.nextInt();
	System.out.print("Enter an integer: ");
	int  b = sc.nextInt();
	System.out.print("Enter an integer: ");
	int  c = sc.nextInt();
	float avg = (a+b+c)/3;
	System.out.println("Average = "+avg);
}}