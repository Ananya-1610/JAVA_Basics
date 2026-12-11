class CalcDemo
{
	int x,y;
	CalcDemo(int a, int b)
	{
		x = a;
		y = b;
	}
	void display()
	{
		System.out.println("x = "+x+" y = "+y);
		System.out.println("Sum = "+(x+y));
		System.out.println("Difference = "+(x-y));
		System.out.println("Product = "+(x*y));
		System.out.println("Quotient = " + (float)x / y);
	}
}
public class Calc{
	public static void main(String[]args){
		CalcDemo a = new CalcDemo(2,6);
		a.display();
	}
}