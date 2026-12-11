class Parent{
	final void display(){
		System.out.println("Final Method");
	}
}
class FinalKeywd extends Parent{
	public static void main(String[]args){
		FinalKeywd c = new FinalKeywd();
		c.display();
	}
}