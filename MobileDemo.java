
import java.util.Scanner;
class Mobile{
	String model;
	double price;

	void getData(){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Mobile's Model : ");
		model = sc.next();
		
		System.out.print("Enter price : ");
		price = sc.nextDouble();
	}
	void display()
	{
		System.out.println("Mobile Details:");
		System.out.println("Model:"+model);
		System.out.println("Price:"+price);
	}
}

public class MobileDemo{
	public static void main(String[]args)
	{
		Mobile m1 = new Mobile();
		m1.getData();
		m1.display();
		
	}
}


