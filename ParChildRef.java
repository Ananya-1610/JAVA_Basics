class Shape{
	void display(){
		System.out.println("Do you think square is a rectangle?");
	}
}
class Rectangle extends Shape{
	void display(){
		System.out.println("Rectangle has opp sides of same length.");
	}
}
class Square extends Rectangle{
	void display(){
		System.out.println("Actually squares are rectangle with all sides of same length.");
	}
}
class ParChildRef{
	public static void main(String[]args){
	//Upcasting
		Square sq = new Square();
		Rectangle rect = sq;
		
		rect.display();
		
	// Downcasting
		Shape s1 = new Rectangle();
		Shape s2 = new Square();
		
		Rectangle r = (Rectangle)s1;
		Square s = (Square)s2;
		
		r.display();
		s.display();
	}
}