import java.util.Scanner;
class Student
{
	int regd;
	String name;
	float marks;
	String status;
	String grade;
	
	int c1=0,c2=0,c3=0;
	float total = 0;
	float max = 0;
		
	void getDetails()
	{
		Scanner sc = new Scanner(System.in);
		regd = sc.nextInt();
		name = sc.nextLine();
		marks = sc.nextFloat();
	}
	void Analysis()
	{		
			//Invalid
			if (marks == -1)
			{
				status = "Absent";
				c1++;
				continue;
			}
			else if(marks>100 || marks<-1)
			{
				System.out.println("Sorry!! INVALID marks.");
				break;
			}
			
			//Pass Fail
			if (marks>35)
			{
				status = "Pass";
				c2++;
			}
			else if (marks<35)
			{
				status = "Fail";
				c3++;
			}
			
			//Average
			total += marks;
			
			//Topper
			if(marks>max)
				max = marks;
			
			//Grade 
			if(marks<100 && marks>92)
				grade = "A+";
			else if(marks<89 && marks>82)
				grade = "A";
			else if(marks<79 && marks>72)
				grade = "B";
			else if(marks<69 && marks>62)
				grade = "C";
			else if(marks<59 && marks>35)
				grade = "D";
		}
	
	void Display()
	{
		System.out.println("REGD : "+regd);
		System.out.println("NAME : "+name);
		System.out.println("MARKS : "+marks);
		System.out.println("GRADE : "+grade);
		System.out.println("STATUS : "+status);	
	}
	void Show()
	{
		System.out.println("No of Student Passed : "+c2);
		System.out.println("No of Student Failed : "+c3);
		System.out.println("No of Student Absent : "+c1);
		
		System.out.println("Highest Score : "+max);
		System.out.println("Average Score : "+(total)/15);
		
	}
}
class StudentProject{
	public static void main(String[]args)
	{
		//Object Creation + get Student details
		for(int i=0;i<15;i++)
		{
			Student  = new Student();
			S.getDetails();
			S.Analysis();
		}
		for(int i=0;i<15;i++)
		{
			S.Display();
		}
		S.Show();
	}
}