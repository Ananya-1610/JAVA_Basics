class Def{
	String name;
	Def(){
		name = "Ananya Krishna S";
	}
	void display(){
		System.out.println("My name is "+name);
	}
}
public class DefCons{
	public static void main(String[]args){
		Def d = new Def();
		d.display();
	}
}