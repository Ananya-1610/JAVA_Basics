class College{
	String name = "SSSIHL";
}
class Student extends College{
	String name = "Sai";
	void display(){
		System.out.println("College's name : "+super.name);
		System.out.println("Student's name : "+name);
		
	}
}
class ClgStudent{
	public static void main(String[]args){
		//Student s1 = new Student();
		//s1.display();
		new Student().display();
	}
}