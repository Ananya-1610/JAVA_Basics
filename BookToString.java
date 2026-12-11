class Book{
	int id;
	String title,author;
	int price;
	
	Book(int id,String title,String author,int price){
		this.id = id;
		this.title = title;
		this.author = author;
		this.price = price;
	}
	public String  toString(){
		return id+"	"+title+"	"+author+"	"+price;
	}
}
class BookToString{
	public static void main(String[]args){
		Book b = new Book(1234,"DHARMA VAHINI","SWAMI",80);
		System.out.println(b);
	}
}