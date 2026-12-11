import java.util.PriorityQueue;
class PriorityQ{
	public static void main(String[]args){
		PriorityQueue<Integer> q = new PriorityQueue<>();
		
		q.add(30);
		q.add(10);
		q.add(20);
		
		System.out.println(q);
		System.out.println(q.poll());
		
		
	}
}