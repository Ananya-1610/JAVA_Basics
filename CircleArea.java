import java.util.Scanner;
class Circle{
	float radius;
	float area;
	
	float calcArea(float r)
	{ 
		area = 3.14f * r * r;
		return (area);
	}
}
public class CircleArea{
	public static void main(String[]args)
	{
		Circle c1 =  new Circle();
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the radius of the circle : ");
		c1.radius = sc.nextFloat();
		
		float a;
		a = c1.calcArea(c1.radius);
		
		System.out.println("Area of the given Circle = "+a+" sq units");
	}
}
