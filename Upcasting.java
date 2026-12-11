/*Type casting 
Upcasting and Downcasting 
Child object to Parent object  == Upcasting*/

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
class Upcasting{
	public static void main(String[]args){
		Dog d = new Dog();
		Animal a = d;
		a.eat();
		//a.bark();
		d.eat();
		d.bark();
		System.out.println(d.equals(a));
	}
}