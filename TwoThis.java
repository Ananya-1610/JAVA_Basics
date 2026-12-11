class Student{
	int id;
	String name;
	
	Student (int id, String name){
		this.id = id;
		this.name = name;
	}
	void display(){
		System.out.println("ID : "+id);
		System.out.println("Name : "+name);
		
	}
}
public class TwoThis{
	public static void main(String[]args){
		//Student s1 = new Student(1001,"Mayuri");
		Student s1 = new Student(1003,"Hiran");
		
		Student s2 = new Student(1002,"Sheethal");
		
		s1.display();
		s2.display();
	}
}