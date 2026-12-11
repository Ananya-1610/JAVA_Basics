import java.lang.InterruptedException;
class ThreadInterrupt{
	static void sleepMethod()throws InterruptedException{
		System.out.println("Sleeping...");
		Thread.sleep(1000);
		System.out.println("Awake");
	}
	public static void main(String[]args){
		try{
			sleepMethod();
		}
		catch(InterruptedException e){
			System.out.println("Thread Interrupted.");
		}
	}
}