class Student{
	int regd;
	String name;;
	static String college = "IISc";
	
	Student(int r,String n){
		regd = r;
		name = n;
	}
	void display(){
		System.out.println(regd+"	"+name+"	"+college);
	}
}
	class StaticStudent{
		public static void main(String[]args){
		Student s1 = new Student(101,"Vasudha");
		Student s2 = new Student(102,"Moorthy");
		Student s3 = new Student(103,"Mrunal");
		Student s4 = new Student(104,"Dheeraj");
	
		s1.display();
		s2.display();
		s3.display();
		s4.display();
	}
}
