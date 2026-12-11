import java.lang.ArithmeticException;
class Election{
	public static void main(String[]args){
		int age = 15;
		
		if(age<18){
			throw new ArithmeticException("NOT eligible to vote.");
		}
		System.out.println("Eligible to vote.");
		
	}
}