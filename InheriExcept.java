import java.lang.Exception;
class MyException extends Exception{
	MyException(String msg){
		super(msg);
	}
}
class InheriExcept{
	public static void main(String[] args){
		try{
			int n = 10;
			if(n==10){
				throw new MyException("Number is not allowed.");
			}
		}
		catch(MyException e){
			System.out.println(e.getMessage());
		}
	}
}