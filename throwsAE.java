import java.lang.ArithmeticException;
class throwsAE{
	static void divide() throws ArithmeticException{
		int n = 13;
		int d = 0;
		
		System.out.println(n/d);
	}
	public static void main(String[]args){
		try{
			divide();
		}
		catch(ArithmeticException e){
			System.out.println("Can't divide by 0.");
		}
	}
}