import java.util.Scanner;
class Student{
	float m1,m2,m3;
	float avg,total;
	String grade;
	
	void EnterMarks(){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your marks for 3 subjects..");
		
		System.out.print("Mark 1: ");
		m1 = sc.nextFloat();
		
		System.out.print("Mark 2: ");
		m2 = sc.nextFloat();
		
		System.out.print("Mark 3: ");
		m3 = sc.nextFloat();
	
	}
	void display_total(){
		total = m1 + m2 + m3;
		System.out.println("Total Marks : "+total);
		
	}
	void display_avg(){
		avg = total/3;
		System.out.println("Average Marks : "+avg);
	}
	void grade(){
		if(avg>=85 && avg<100){
			grade = "A";
		}
		else if(avg>=75 && avg<85){
			grade = "B";
		}
		else if(avg>=65 && avg<75){
			grade = "C";
		}
		else if(avg>=55 && avg<65){
			grade = "D";
		}
		else{
			grade = "Fail";
		}
		System.out.println("Grade : "+grade);
	}
}
public class StudentMarkSystem{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);

		Student s1 = new Student();
		
		System.out.println("1.Enter Marks\n2.Display Total\n3.Display Average\n4.Display Grade\n");
		
		for(int i=0;i<4;i++){
			
			System.out.print("Choose any option :");

			int opt = sc.nextInt();
			switch(opt){
				case 1:
					s1.EnterMarks();
					break;
				case 2:
					s1.display_total();
					break;
				case 3:
					s1.display_avg();
					break;
				case 4:
					s1.grade();
					break;
				default:
					System.out.println("Invalid Option");
				}
		}
		
	}
	

}