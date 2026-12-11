class Parent{
void display(){
	System.out.println("Parent display.");
}
}
class Child extends Parent{
	@Override
	void display(){
	super.display();
	System.out.println("Child display");
	}
}
class superOverride{
	public static void main(String[]args){
		Child c = new Child();
		c.display();
	}
}