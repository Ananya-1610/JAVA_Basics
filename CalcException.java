import java.util.Scanner;
import java.lang.ArithmeticException;
class CalcException{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		int a,b,ch;
		System.out.print("Enter an integer(a):");
		a = sc.nextInt();
		System.out.print("Enter an integer(b):");
		b = sc.nextInt();
		
		while(true){
			System.out.println("1.ADD\n2.SUBTRACT\n3.MULTIPLY\n4.DIVIDE\n5.EXIT\n");
			System.out.print("Enter your choice : ");
			ch = sc.nextInt();
			switch(ch){
				case 1:
					System.out.println("Sum : "+(a+b));
					break;
				case 2:
					System.out.println("Difference : "+(a-b));
					break;
				case 3:
					System.out.println("Product : "+(a*b));
					break;
				case 4:
					try{
						if(b == 0){
							throw new ArithmeticException();
						}
					System.out.println("Quotient : "+(a/b));
						
					}
					catch(ArithmeticException e){
						System.out.println("Division cant be performed.");
					}
					finally{
					System.out.println("Arithmetic Operations Successfully Completed...");
					}
					break;
					
				case 5:
					System.exit(0);
				default:
					System.out.println("Invalid Choice");
			}
		}	
		
		
	}
}