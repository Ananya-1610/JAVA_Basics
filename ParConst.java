import java.util.Scanner;
class Para{
	String name;
	Para(String n){
		name = n;
	}
	void display(){
		System.out.println("My name is "+name);
	}
}
public class ParConst{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your name : ");
		String x = sc.nextLine();
		Para d = new Para(x);
		d.display();
	}
}