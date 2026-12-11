import java.lang.Exception;
class throwsmethod{
	static void method1() throws Exception{
		throw new Exception("Exception in method");
	}
	static void method2()throws Exception{
		method1();
	}
	public static void main(String[]args){
		try{
			method2();
		}
		catch(Exception e){
			System.out.println(e.getMessage());
		}
	}
}