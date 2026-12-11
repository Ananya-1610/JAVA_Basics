class NeonNumber{
	public static void main(String[]args){
		int num = 9;
		int sum = 0;
		if(num!=0)
		{
			int n = num;
			int sq = num * num;
			while(sq>0){
				int dig = sq % 10;
				sum = sum + dig;
				sq = sq / 10;
			}
			if(sum == n)
				System.out.println("9 is a neon number.");
			else
				System.out.println("9 is  not a neon number.");
				
		}
	}
}