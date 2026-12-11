class Student{
	String name;
	int age;
	
	Student(){
		name = null;
		age = 0;		
	}
	Student(String name){
		this.name = name;
		age = 0;
	}
	Student(String name, int age)
	{
		this.name = name;
		this.age = age;
	}
	void display(){
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
	}
}
public class ConstructorOverloading{
	public static void main(String[]args){
		Student s1 = new Student();
		Student s2 = new Student("Kanmani");
		Student s3 = new Student("Nila",15);
		s1.display();
		s2.display();
		s3.display();
	}
}
