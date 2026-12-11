class object
{
	String name = "Ravi";
	int age = 20;
	void display()
	 {
	System.out.println("Name: " + name);
	System.out.println("Age : " + age);
}
}
public class objectDemo 
{
	public static void main(String[] args) 
	{
	object s = new object();
	s.display();
	}
}