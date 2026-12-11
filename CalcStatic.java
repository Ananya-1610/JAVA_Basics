/*
class CalcStatic{
	static int square(int n){
		return n*n;
	}
	public static void main(String[]args){
		System.out.println("Square = "+CalcStatic.square(10));
	}
}*/


class CalcStatic{
	static int addition(int x,int y){
		return x+y;
	}
	
	static int subtraction(int x,int y){
		return x-y;
	}
	
	static int multiplication(int x,int y){
		return x*y;
	}
	
	static Float division(Float x,Float y){
		return x/y;
	}
	
	public static void main(String[]args){
	
		System.out.println("x = 10 ; 	y = 4");
		
		System.out.println("Sum : "+addition(10,4));
		System.out.println("Difference : "+subtraction(10,4));
		System.out.println("Product : "+multiplication(10,4));
		System.out.println("Quotient : "+division(10.0f,4.0f));
		
	}
	
}