class Demo{
	Demo(){
		this(10);
		System.out.println("Default");
	}
	Demo(int x){
		this(10,20);
		System.out.println(x);
	}
	Demo(int x,int y){
		System.out.println(x+y);
	}
}
public class ChainConst{
	public static void main(String[]args){
		//new Demo();
		Demo d = new Demo();
	}
}