import java.util.Scanner;
class Swap{
	public static void main(String[]args){
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter an integer: ");
	int a = sc.nextInt();
	System.out.print("Enter an integer: ");
	int  b = sc.nextInt();
	int temp = a;
	a = b;
	b = temp;
	System.out.println("a= "+a);
	System.out.println("b= "+b);
	}
}