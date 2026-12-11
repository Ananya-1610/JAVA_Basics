class Student{
    private int marks = 90;

    public void display(){
        System.out.println("Marks = "+marks);
    }
}

public class AS{
    public static void main(String[]args){
        Student s = new Student();
        s.display();
    }
}