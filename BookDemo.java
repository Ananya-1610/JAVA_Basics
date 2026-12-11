import java.util.Scanner;
class Book{
	String bname;
	String author;
	
	void getData(){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Book's Title : ");
		bname = sc.next();
		
		System.out.print("Enter Author's name : ");
		author = sc.next();
	}
	
	void display()
	{System.out.println("Book's Title : "+bname);
	 System.out.println("Author's name : "+author);
	}
}

public class BookDemo{
	public static void main(String[]args)
	{
		Book b1 = new Book();
		Book b2 = new Book();
		
		b1.getData();
		b1.display();
		
		b2.getData();
		b2.display();
	}
}
