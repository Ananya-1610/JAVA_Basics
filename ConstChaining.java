class Student{
	String name;
	int age;
	String course;
	
	Student(){
		this("Sai",19);
	}
	Student(String sname,int age){
		this("Sai",19,"CS");
	}
	Student(String n,int a,String c)
	{
		name = n;
		age = a;
		course = c;
	}
	void display(){
		System.out.println("Name : "+ name);
		System.out.println("Age : "+ age);
		System.out.println("Course : "+ course);
		
	}
	
}
public class ConstChaining{
	public static void main(String[]args){
	Student s1 = new Student();
	s1.display();
	}
}