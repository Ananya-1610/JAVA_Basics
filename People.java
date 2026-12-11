class Person{
	String name;
	int age;
	
	Person(String name,int age){
		this.name = name;
		this.age = age;
	}
	
	void display(){
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
	}
}
public class People{
	public static void main(String[]args){
		Person p1 = new Person("Ravi",25);
		Person p2 = new Person("Sita",30);
		
		if(p1.age > p2.age){
			System.out.println("Ravi is older.");
		}
		else
			System.out.println("Sita is older.");
	}
}