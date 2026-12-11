import java.util.HashSet;
class Hash{
	public static void main(String[]args){
		HashSet<Integer> numbers = new HashSet<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(10);
		
		System.out.println(numbers);		
	}
	
}
// no insertion order
// no  duplicates