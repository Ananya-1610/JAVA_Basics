class Student{
	int id = 101;
	String name = "Ananya";
	
	public String toString(){
		return id+" "+name;
	}
}
class ToStringFn{
	public static void main(String[]args){
		Student s = new Student();
		System.out.println(s);
	}
}