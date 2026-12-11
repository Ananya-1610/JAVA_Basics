class Person{
	void walk(){
		System.out.println("Person can walk.");
	}
}
class Student extends Person{
	void study(){
		System.out.println("Student studies.");
	}
}
class InheriMethod{
	public static void main(String[]args){
		Student s = new Student();
		s.walk();
		s.study();
		//new Person().study(); not possible
	}
}