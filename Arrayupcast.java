class Animal{
	void sound(){
		System.out.println("Animal Sound");
	}
}
class Dog extends Animal{
	void bark(){
		System.out.println("Dog barks");
		
	}
}
class Arrayupcast{
	public static void main(String[]args){
		Dog[] dog = new Dog[2];
		dog[0] = new Dog();
		dog[1] = new Dog();
		
		Animal[] animals = dog;
		animals[0].sound();
		
	}
}