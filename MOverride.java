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
class MOverride{
	public static void main(String[]args){
		Lion l = new Lion();
		l.sound();
		new Monkey().sound();
	}
}