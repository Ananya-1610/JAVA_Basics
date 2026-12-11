class Array{
	public static void main(String[]args){
		int[] marks = {67,90,100,32};
		for(int i = 0;i<marks.length;i++){
			System.out.print(marks[i]+"	");
		}
		//Sum
		int sum = 0;
		for(int n:marks){
			sum+=n;
		}
		System.out.println("Sum = "+sum);
		//Max
		int min = marks[0];
		int max = marks[0];
		for(int n:marks){
			if(n<min)
				min = n;
			if(n>max)
				max = n;
		}
		System.out.println("Max : "+max);
		System.out.println("Min : "+min);
		
		//Reverse
		for(int i= marks.length-1;i>=0;i--)
			System.out.print(marks[i]+"	");
		
		//Even and Odd
		System.out.println("\nEven Numbers");
		for(int i = 0;i<marks.length;i++){
			if(marks[i]%2==0)
				System.out.print(marks[i]+"	");
		}
		System.out.println("\nOdd Numbers");
		for(int i = 0;i<marks.length;i++){
			if(marks[i]%2!=0)
				System.out.print(marks[i]+"	");
		}
	}
}