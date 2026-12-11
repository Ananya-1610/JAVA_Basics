import java.lang.ArithmeticException;
import java.lang.ArrayIndexOutOfBoundsException;
class ExceptionDivArray{
	public static void main(String[]args){
		int a[]={16,1,24,2};
		int x = 19;
		int y = 0;
		
		try{
			if(y == 0){
				throw new ArithmeticException();
			}
				System.out.println("Quotient : "+(x/y));	
			}
		catch(ArithmeticException e){
				System.out.println("Division by zero is not defined.");
			}
		try{
			System.out.println(a[8]);
			throw new ArrayIndexOutOfBoundsException();
		}
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Array Out Of Range");
		}
		finally{
			System.out.println("Program Ends..");
		}
	}
}