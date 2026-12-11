/*Type casting 
Upcasting and Downcasting 
Child object to Parent object  == Upcasting
Parent to Child == Downcasting*/

class Animal{
	void eat(){
		System.out.println("Animal eats..");
	}
}
class Dog extends Animal{
	void bark(){
		System.out.println("Dog barks..");
	}
}
class Downcasting{
	public static void main(String[]args){
		Animal a = new Dog();
		Dog d = (Dog)a;
		d.eat();
		d.bark();
		System.out.println(d.equals(a));
	}
}
/*
if(a instanceof Dog){
	Dog d = (Dog)d;
	d.bark;
}*/