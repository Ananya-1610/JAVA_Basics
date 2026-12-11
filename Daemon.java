class Daemon extends Thread{
	public void run(){
		while(true){
			System.out.println("Daemon thread running");
			try{
				Thread.sleep(1000);
			}
			catch(InterruptedException e){
				break;
			}
		}
	}
	public static void main(String[]args){
		Daemon t =  new Daemon();
		t.setDaemon(true);
		t.start();
		System.out.println("Main Thread Completed");
	}
}