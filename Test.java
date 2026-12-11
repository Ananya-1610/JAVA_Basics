import pack1.Stdpack;
import pack1.Course;
//import pack1.*; 				acess all files
public class Test{
	public static void main(String[]args){
		Stdpack s = new Stdpack();
		Course c = new Course();
		s.display();
		c.CourseDetails();
	}
}
/*
C:\Users\Acer>cd JAVA

C:\Users\Acer\JAVA>javac pack1\Stdpack.java

C:\Users\Acer\JAVA>javac Test.java

C:\Users\Acer\JAVA>java Test.java
Hello from Student class
This class belongs to pack 1

*/