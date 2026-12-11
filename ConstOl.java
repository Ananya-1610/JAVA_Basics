class Person{
	String name;
	int age;
	String place;
	int SSN;
	String course;
	int year;
	float cgpa;
	
	Person(){
		name = "Oormila";		
	}
	Person(int age){
		this.age = age;
	}
	Person(String place, int SSN)
	{
		this.place = place;
		this.SSN = SSN;
	}
	Person(String course, int year, float cgpa)
	{
		this.course = course;
		this.year = year;
		this.cgpa = cgpa;
	}
	void display1(){
		System.out.println("Name : "+name);		
	}
	void display2(){
		System.out.println("Age : "+age);		
	}
	void display3(){
		System.out.println("Place : "+place);
		System.out.println("SSN : "+SSN);	
	}
	void display4(){
		System.out.println("Course : "+course);
		System.out.println("Year of Study : "+year);
		System.out.println("CGPA : "+cgpa);		
	}
}
public class ConstOl{
	public static void main(String[]args){
		Person s1 = new Person();
		Person s2 = new Person(19);
		Person s3 = new Person("Mithila",123456);
		Person s4 = new Person("Comp.Sci",3,8.3f);
		
		s1.display1();
		s2.display2();
		s3.display3();
		s4.display4();
	}
}
