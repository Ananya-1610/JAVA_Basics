class Syn2{
	synchronized void display(){
		try{
			wait();
		}
		catch(InterruptedException e){
			System.out.println(e);
		}
		System.out.println("Thread Resumed");
	}
	synchronized void resumeThread(){
		notify();
	}
	public static void main(String[]args){
		Syn2 d = new Syn2();
		Thread t = new Thread(()->d.display());
		t.start();
		try{
			Thread.sleep(1000);
		}
		catch(InterruptedException e){
			System.out.println(e);
		}
		d.resumeThread();
	}
}