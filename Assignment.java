//1.-ve/+ve/0
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer : ");
        int a = sc.nextInt();
        
        if(a>0)
        {
            System.out.println(a+" is positive.");
        }
        else if(a<0)
        {
            System.out.println(a+" is negative.");
        }
        else
        {
            System.out.println(a+" = 0");
        }
        
    }
}

//3.Largest of 2 nos
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		
        System.out.print("Enter an integer : ");
        int a = sc.nextInt();
		
		System.out.print("Enter an integer : ");
        int b = sc.nextInt();
        
        if(a>b)
        {
            System.out.println(a+">"+b);
        }
        else
        {
            System.out.println(a+"<"+b);
        }
        
    }
}

//4.LArgest of 3 nos
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		
        System.out.print("Enter an integer : ");
        int a = sc.nextInt();
		
		System.out.print("Enter an integer : ");
        int b = sc.nextInt();
		
		System.out.print("Enter an integer : ");
        int c = sc.nextInt();
        
        if(a>=b && a>=c)
        {
            System.out.println(a+" is greatest");
        }
        else if(b>=a && b>=c)
        {
            System.out.println(b+" is greatest");
        }
		else if(c>=a && c>=b)
        {
            System.out.println(c+" is greatest");
        }
        
    }
}

//5.Name of the day Switch
import java.util.Scanner;
class SwitchCase{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Choose any integer (from 1 to 7)");
		
		int ch = sc.nextInt();
		switch(ch)
		{
			case 1:
				System.out.println("Sunday");
				break;
			case 2:
				System.out.println("Monday");
				break;
			case 3:
				System.out.println("Tuesday");
				break;
			case 4:
				System.out.println("Wednesday");
				break;
			case 5:
				System.out.println("Thursday");
				break;
			case 6:
				System.out.println("Friday");
				break;
			case 7:
				System.out.println("Saturday");
				break;
			default:
				System.out.println("Invalid Choice");
		}
	}
}

//6. Switch Calculator
import java.util.Scanner;
class SwitchCase{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter any integer : ");
		int a = sc.nextInt();
		
		System.out.println("Enter any integer : ");
		int b = sc.nextInt();
		
		System.out.print("1.Add\n2.Subtract\n3.Multiply\n4.Divide\n");
		System.out.print("Choose any of these options(1-4) : ");
		
		int ch = sc.nextInt();
		
		switch(ch)
		{
			case 1:
			
				System.out.println("Sum = "+(a+b));
				break;
			case 2:
				System.out.println("Difference = "+(a-b));
				break;
			case 3:
				System.out.println("Product = "+(a*b));
				break;
			case 4:
				System.out.println("Quotient = "+(a/b));
				break;
			default:
				System.out.println("Invalid Choice");
		}
	}
}

//7. Nos from 1 -20
public class For{
	public static void main(String[]args)
	{
		for(int i=1;i<=20;i++)
		{
			System.out.print(i+"	");
		}
	}
}

//8. Nos from 20 - 1
public class For{
	public static void main(String[]args)
	{
		for(int i=20;i>=1;i--)
		{
			System.out.print(i+"	");
		}
	}
}
//9. Multiplication table
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		
        System.out.print("Enter an integer : ");
        int a = sc.nextInt();
		
		for(int i=1;i<=10;i++)
		{
			System.out.println(a+" * "+i+" = "+(a*i));
		}
        
    }
}
//10 Sum of first n natural nos
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		
        System.out.print("Enter an integer : ");
        int a = sc.nextInt();
		
		int sum = 0;
		
		for(int i=1;i<=a;i++)
		{
			sum = sum + i;
		}
		System.out.println("Sum = "+sum);
        
    }
}
//11. 
import java.util.Scanner;
class Continue{
	public static void main(String[]args){
		int i;
		for(i=1;i<=100;i++)
		{
			if(i%5 == 0)
			{continue;
			}
			System.out.print(i+"	");
		}
	}
	
}
