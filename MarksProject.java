import java.lang.Exception;
import java.util.Scanner;

//Custom Exception - inheritance

class InvalidMarksException extends Exception{
	InvalidMarksException(String message){
		super(message);
	}
}
class FailException extends Exception{
	FailException(String message){
		super(message);
	}
}
public class MarksProject{
	static void validateMarks(int marks) throws InvalidMarksException{
		if(marks<0 || marks>100){
			throw new InvalidMarksException("Inavalid marks! MArks must be 0 and 100.");
		}
	}

	static void checkResult(int total, int subjects) throws FailException{
		double percentage = (double)total/subjects;
		
		if(percentage < 40){
			throw new FailException("Student failed! Percentage is below 40%");
		}
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		try
		{
			System.out.print("Enter Student's Name : ");
			String name = sc.next();
			
			System.out.print("Enter Regd No : ");
			int regd = sc.nextInt();
			
			System.out.print("Enter no. of Subjects : ");
			int subjects = sc.nextInt();
			
			int total = 0;
			for(int i=1; i<=subjects; i++){
				System.out.print("Enter marks for the subject"+i+" : ");
				int marks = sc.nextInt();
				
				validateMarks(marks);
				
				total += marks;
			}
			checkResult(total,subjects);
			
			double percentage = (double)total/subjects;
			
			System.out.println("\n	~~~~~~~EXAM RESULTS~~~~~~~	\n");
			System.out.println("Student's Name : "+name);
			System.out.println("Regd No : "+regd);
			System.out.println("Total Marks : "+total);
			System.out.println("Percentage : "+percentage+"%");
			System.out.println("Result : PASS");
		}
		catch(InvalidMarksException e){
			System.out.println(e.getMessage());
		}
		catch(FailException e){
			System.out.println(e.getMessage());
		}
		finally{
			System.out.println("\nExamination Process Completed!\n");
		}
		sc.close();
	}
}
