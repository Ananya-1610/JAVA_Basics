class Student{
	String name;
	int marks;
	void setData(String n,int m)
	{
		name = n;
		marks = m;
	}
	void display()
	{
		System.out.println(name+"~"+marks);
	}
}
public class StdDem{
	public static void main(String[]args)
	{
		Student s = new Student();
		s.setData("Radha",98);
		s.display();
	}
}