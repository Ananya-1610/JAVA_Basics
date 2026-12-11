import java.lang.Exception;
import java.util.Scanner;
class MarksException{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your marks : ");
		float cgpa = sc.nextFloat();
		try{
			if(cgpa<=0){
				throw new Exception();
			}
		}
		catch(Exception e){
			System.out.println("Invalid Marks.");
		}
		finally{
			System.out.println("Swami says,'You have come here not for marks but for remarks.'");
		}
		
	}
}