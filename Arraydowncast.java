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
        Animal[] animals={
            new Dog(),
            new Cow()
        };
		for(Animal a:animals)
		{
            a.sound();
        }
	}
}