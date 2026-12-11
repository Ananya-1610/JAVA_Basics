class Student
{
	String name;
	int age;
	void display()
	{
		System.out.println(name+" ~ "+age);
	}
}
class StudentDemo{
	public static void main(String[]args)
	{
		Student s1 = new Student();
		Student s2 = new Student();
		
		s1.name = "Ananya";
		s1.age = 19;
		
		s2.name = "Athulya";
		s2.age = 26;
		
		s1.display();
		s2.display();
	}
}