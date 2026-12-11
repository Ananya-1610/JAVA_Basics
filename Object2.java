class Object{
	String country = "India";
	String capital = "New Delhi";
	void display()
	{
		System.out.println("Country = "+country);
		System.out.println("Capital = "+capital);
	}
}
class Object2{
	public static void main(String[]args)
	{
		Object c = new Object();
		c.display();
	}
}