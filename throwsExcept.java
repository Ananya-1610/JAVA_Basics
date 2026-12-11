import java.lang.Exception;
class throwsExcept{
	static void checkNumber() throws Exception{
		int n = -3;
		if(n<0){
			throw new Exception("-ve no.");
		}
		System.out.println("+ve no");
	}
	public static void main(String[]args){
		try{
			checkNumber();
		}
		catch(Exception e){
			System.out.println(e.getMessage());
		}
	}
}