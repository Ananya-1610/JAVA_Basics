//the last clg name is taken as the static variable for all objects.. Here both objects will show clg name as VIT.
class Student{
	int rollNo;
	String name;
	static String college = "SSSIHL";
	
	Student(int r,String n,String clg){
		rollNo = r;
		name = n;
		college = clg;
	}
	void display(){
		System.out.println(rollNo+"	"+name+"	"+college);
	}
}
class Statickw{
	public static void main(String[]args){
		Student s1 = new Student(101,"Sudha","IITM");
		Student s2 = new Student(102,"Moorthy","VIT");
		
		s1.display();
		s2.display();
	}
}
/*
class Student{
	int rollNo;
	String name;
	static String college = "SSSIHL";
	
	Student(int r,String n){
		rollNo = r;
		name = n;
	}
	void display(){
		System.out.println(rollNo+"	"+name+"	"+college);
	}
}
class Statickw{
	public static void main(String[]args){
		Student s1 = new Student(101,"Sudha");
		Student s2 = new Student(102,"Moorthy");
		
		s1.display();
		s2.display();
	}
}
*/