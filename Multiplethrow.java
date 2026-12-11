import java.lang.ArithmeticException;
import java.lang.Exception;
class Multiplethrow{
	static void calculate() throws ArithmeticException,Exception{
		int a = 10;
		int b = 5;
		
		if(b==0){
		throw new ArithmeticException("div by 0");}
		
		if(a>5){
			throw new Exception("Exception occured.");
		}
	}
	public static void main(String[]args){
		try{
			calculate();
		}
		catch(ArithmeticException e1){
			System.out.println(e1.getMessage());
		}
		try{
			calculate();
		}
		
		catch(Exception e2){
			System.out.println(e2.getMessage());
		}
	}
}