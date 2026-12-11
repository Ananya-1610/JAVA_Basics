abstract class Shape{
	abstract void area();
	abstract void perimeter();
	void display(){
		System.out.println("The Area and Perimeter is given below.");
	}
}
class Rectangle extends Shape{
	int length = 10;
	int breadth = 5;
	
	void area(){
		System.out.println("Area : "+(length*breadth));
	}
	void perimeter(){
		System.out.println("Perimeter : "+ 2*(length+breadth));
	}
}
class AbstractMethods{
	public static void main(String[]args){
		Rectangle r =  new Rectangle();
		r.area();
		r.perimeter();
	}
}