class Person{
	String name = "Swami";
}
class Student extends Person{
	String name = "students";
	
	void display(){
		System.out.println("Swami's Property are His "+name);
		System.out.println("Guardian : "+super.name);
		
	}
}

public class ExtendsKeywd{
	public static void main(String[]args){
		Student s = new Student();
		s.display();
	}
}