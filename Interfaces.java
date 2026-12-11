interface A{
	void showA();
}
interface B{
	void showB();
}
class Interfaces implements A,B{
	public void showA(){
		System.out.println("Interface A");
	}
	public void showB(){
		System.out.println("Interface B");
	}
	public static void main(String[]args){
		Interfaces obj = new Interfaces();
		
		obj.showA();
		obj.showB();
	}
	
}