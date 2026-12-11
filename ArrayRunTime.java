import java.util.Scanner;
class ArrayRunTime{
	public static void main(String[]args){
		System.out.print("Enter the no of terms: ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		int i;
		int[] a = new int[5];
		for(i=0; i<n; i++){
			System.out.print("Enter a["+i+"] = ");
			a[i] = sc.nextInt();
		}
		for(i=0; i<n; i++){
			System.out.println(a[i]+"	");
		}
	}
}