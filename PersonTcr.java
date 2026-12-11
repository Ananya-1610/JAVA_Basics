class Person{
	void display()
	{
		System.out.println("Not all persons can become a teacher!");
	}
}
class Teacher extends Person{
	void show(){
		System.out.println("A teacher shapes the generation..");
	}
}
class PersonTcr{
	public static void main(String[]args){
		Teacher t = new Teacher();
		Person p = t;
		p.display();
	}
}