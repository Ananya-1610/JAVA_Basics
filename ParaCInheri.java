class Person{
	Person(String name){
		System.out.println("Name : "+name);
	}
}
class Student extends Person{
	Student(){
		super("Ananya");
		System.out.println("Student Const");
	}
}
class ParaCInheri{
	public static void main(String[]args){
		Student s = new Student();
	}
}
