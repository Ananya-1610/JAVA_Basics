class Person{
	Person(){
		System.out.println("Person Constructor");
	}
}
class Teacher extends Person{
	Teacher(){
		super();
		System.out.println("Teacher Constructor");
	}
}
public class superConst{
	public static void main(String[]args){
		new Teacher();
	}
}