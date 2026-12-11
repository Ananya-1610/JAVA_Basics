import java.util.Scanner;
class Add{
	public static void main(String[]args){
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter an integer: ");
	int a = sc.nextInt();
	System.out.print("Enter an integer: ");
	int  b = sc.nextInt();
	int sum = a + b;
	System.out.println("Sum = "+sum);
	}
}