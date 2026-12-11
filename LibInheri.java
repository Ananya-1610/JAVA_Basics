class Library{
	String Librarian;
	Library(){
		Librarian = "Sairam";
	}
	void display(){
		System.out.println("Librarian's name : "+Librarian);
	}
}
class Book extends Library{
	int BookID;
	String title;
	Book(){
		BookID = 2579;
		title = "The Secret";
	}
	void display(){
		super.display();
		System.out.println("Book ID : "+BookID);
		System.out.println("Title : "+title);
	}
}
class LibInheri{
	public static void main(String[]args){
		Book b = new Book();
		b.display();
	}
}