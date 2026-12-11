class Animal{
	void sound(){
		System.out.println("Animal Sound");
	}
}
class Dog extends Animal{
	void sound(){
		System.out.println("Dog barks");
		
	}
}
class Cow extends Animal{
	void sound(){
		System.out.println("Cow moos");
		
	}
}
class Arraydowncast{
	public static void main(String[]args){
        Dog[] dogs = new Dog[2];
        Animal[] animals = dogs;
        animals[0] = new Dog();
        animals[1] = new Cow();
	}
}