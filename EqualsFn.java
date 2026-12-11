class Student{
	int id;
	Student(int roll){
		this.id = roll;
	}
}
class EqualsFn{
	public static void main(String[]args){
		Student s1 = new Student(2003);
		Student s2 = s1;
		Student s3 = new Student(101);
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
		
	}
}