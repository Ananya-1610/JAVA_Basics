class Student{
	Student getObject(){
		return this;
	}
	void display(){
		System.out.println("Current Object Returned");
	}
}
public class returnthis{
	public static void main(String[]args){
		Student s = new Student();
		s.getObject().display();
	}
}