class Student{
   // private int marks = 90;
   public int marks = 90;
}

public class Error{
    public static void main(String[]args){
        Student s = new Student();
        System.out.println("Marks = "+s.marks);

    }
}