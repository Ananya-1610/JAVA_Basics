
class Car{
	String brand;
	double price;
	
	void SetData(String bname,double amt)
	{
		brand = bname;
		price = amt;
	}
	
	void display()
	{
		System.out.println("Car Details:");
		System.out.println("Brand Name:"+brand);
		System.out.println("Price:"+price);
	}
}

public class CarDemo{
	public static void main(String[]args)
	{
		Car c1 = new Car();
		c1.SetData("Kia",35700000.58);
		c1.display();
		
	}
}