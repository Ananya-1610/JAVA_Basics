class Animal{
	void sound(){
		System.out.println("Animals make sound.");
	}
}
class Lion extends Animal{
	@Override
	void sound(){
		System.out.println("Lion roars.");
	}
}
class Monkey extends Animal{
	@Override
	void sound(){
		System.out.println("Monkey chatters.");
	}
}
class Poly{
	public static void main(String[]args){
		Animal a;
		a = new Lion();
		a.sound();
		
		a = new Monkey();
		a.sound();
	}
}
