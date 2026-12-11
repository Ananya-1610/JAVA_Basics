import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Arraysum{
	public static void main(String[]args){
		ArrayList<Integer> numbers = new ArrayList<>();
		numbers.add(10);
		numbers.add(15);
		numbers.add(88);
		
		int sum =0 ;
		int max = 0;
		int min = numbers.get(0);
		
		for(int nos:numbers){
			sum+=nos;
			if(nos>max)
				max = nos;
			if(nos<min)
				min = nos;
		}
		System.out.println("Sum : "+sum);
		System.out.println("Max : "+max);
		System.out.println("Min : "+min);
		
		Collections.sort(numbers);
		System.out.println(numbers);
		
		Collections.sort(numbers, Collections.reverseOrder());
		System.out.println(numbers);
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the no of elements to be added to curr list : ");
		int n = sc.nextInt();
		
		System.out.println("Enter elements ");
		for(int i=0; i<n; i++)
		{
			numbers.add(sc.nextInt());
		}
		System.out.println(numbers);
		
		
	}
}