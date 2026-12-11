import java.util.Scanner;
class AreaRectangle{
	public static void main(String[]args)
	{
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter an length: ");
	int l = sc.nextInt();
	System.out.print("Enter an breadth: ");
	int  b = sc.nextInt();
	int area = l * b;
	System.out.println("Area = "+area);
	
	}
}