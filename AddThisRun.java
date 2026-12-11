import java.util.Scanner;
class Add{
	Add(){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter an int for x : ");
		int m = sc.nextInt();
		
		System.out.print("Enter an int for y : ");
		int n = sc.nextInt();
		
		this(m,n);
		
	}
	Add(int x,int y){
		System.out.println("Sum = " +(x+y));
	}
}
public class AddThisRun{
	public static void main(String[]args){
		
		Add s = new Add();
	}
}