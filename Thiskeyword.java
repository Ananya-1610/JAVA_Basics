class Student{
	Student(){
		this(100);
		System.out.println("default constructor");
	}
	Student(int x){
		System.out.println("Parameterized Constructor called . Then the value of x is "+x);
	}
}
public class Thiskeyword{
	public static void main(String[]args){
		Student s = new Student();
	}
}