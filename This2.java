class Student{
	void display(Student s){
		System.out.println("Obbject Received");
	}
	void show(){
		display(this);
	}
}
public class This2{
	public static void main(String[] args){
		Student s = new Student();
		s.show();
		
	}
}