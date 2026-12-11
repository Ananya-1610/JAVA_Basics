//Q1
class Object{
	int n=1;
    public String toString(){
    	return n+"	";}}
class Employee extends Object{
	int id;
    String name;
    int salary;
    Employee(){
    	id=1;
        name="Sai";
        salary=1000;
        }
    @Override
    public String toString(){
    	return id+";"+name+";"+salary;}
     }
class Main{
	public static  void main(String[]args){
    	Employee e = new Employee();
        System.out.println(e);
        }
    }
//Q2
class A{
	A(){
		System.out.println("A Constructor");
	}
}
class B extends A{
	B(){
		System.out.println("B Constructor");
	}
}
class Main{
	public static void main(String[]args){
		B obj = new B();
	}
}

//Q3
class Calculator{
	static void add(int x,int y){
		System.out.println("Sum = "+(x+y));
	}
	static void subtract(int x,int y){
		System.out.println("Difference = "+(x-y));
	}
	static void multiply(int x,int y){
		System.out.println("Product = "+(x*y));
	}
	static void divide(int x,int y){
		System.out.println("Quotient = "+(x/y));
	}
}
class Main{
	public static void main(String[]args){
		Calculator.add(5,3);
		Calculator.subtract(5,3);
		Calculator.multiply(5,3);
		Calculator.divide(5,3);
	}
}
//Q4
class Student{
	int roll;
	String name;
	Student(int roll, String name){
		this.roll = roll;
		this.name = name;
	}
}
class Main{
	public static void main(String[]args){
		Student s1 = new Student(1,"Sai");
		Student s2 = new Student(2,"Ram");
		Student s3 = s1;
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
		
	}
}
//Q5
class Animal{
	void show1(){
		System.out.println("Animal Class");
	}
}
class Dog extends Animal{
	void show2(){
		System.out.println("Dog inherited from Animal Class");
	}
}
class Cat extends Animal{
	void show3(){
		System.out.println("Cat inherited from Animal Class");
	}
}
class Main{
	public static void main(String[]args){
		Dog d = new Dog();
		Animal a1 = d;
		a1.show1();
		
		Cat c = new Cat();
		Animal a2 = c;
		a2.show1();
	}
}