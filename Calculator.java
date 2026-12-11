class Calc
{
	int x,y;
	float a,b;
	
	Calc(int l,int m){
		this.x = l;
		this.y = m;
	}
	Calc(float l,float m){
		this.a = l;
		this.b= m;
	}
	void displayInt(){		
		System.out.println("Sum: "+(x+y));
		System.out.println("Difference: "+(x-y));
		System.out.println("Product: "+(x*y));
		System.out.println("Quotient: "+(x/y));
		System.out.println("Remainder: "+(x%y));
	}
	void displayFloat(){		
		System.out.println("Sum: "+(a+b));
		System.out.println("Difference: "+(a-b));
		System.out.println("Product: "+(a*b));
		System.out.println("Quotient: "+(a/b));
		System.out.println("Remainder: "+(a%b));
	}
}
public class Calculator{
	public static void main(String[]args){
		Calc c1 = new Calc(8,2);
		Calc c2 = new Calc(9.5f,4.0f);
		c1.displayInt();
		c2.displayFloat();
		
	}	
}
