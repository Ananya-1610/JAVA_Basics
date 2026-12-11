class Add{
	Add(){
		this(12,10);
		System.out.println("default constructor");
	}
	Add(int x,int y){
		System.out.println("Sum = "+(x+y));
	}
}
public class Addthis{
	public static void main(String[]args){
		Add s = new Add();
	}
}