/*1. create a class named circle
2. Declare the data as radius and cost
3. Create a overload constructor with radius 1.0 and cost 100 
4. Para. const should accept only  the radius
5. Para. const should accept both  the radius and the cost
6. Create a method CalculateArea to  calculate the area of the  circle
7. Create a method CalculateCircum to calculate thee circumference of the  circle
8. Create a display method  to print radius, cost, area, circumference
9. In main, declare objects.*/

class Circle{
	float radius;
	int cost;
	float area;
	float circumference;
	Circle(){
		radius = 1.0f;
		cost = 100;
	}
	Circle(float radius){
		this.radius = radius;
		cost = 0;
	}
	Circle(float radius,int cost){
		this.radius = radius;
		this.cost = cost;
	}
	void CalculateArea()
	{
		area = 3.14f*radius*radius;
	}
	void CalculateCircum()
	{
		circumference = 2*3.14f*radius;
	}
	void display(){
		System.out.println("\n   Circle Details  \n");
		System.out.println("Radius : "+radius);
		System.out.println("Cost : "+cost);
		System.out.println("Area : "+area);
		System.out.println("Circumference : "+circumference);	
	}
}
public class CircleDetails{
	public static void main(String[]args){
		Circle c1 = new Circle();
		Circle c2 = new Circle(2.5f);
		Circle c3 = new Circle(3.0f,200);
		
		c1.CalculateArea();
		c1.CalculateCircum();
		c1.display();
		
		c2.CalculateArea();
		c2.CalculateCircum();
		c2.display();
	
		c3.CalculateArea();
		c3.CalculateCircum();
		c3.display();
		
	}
}