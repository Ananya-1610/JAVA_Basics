class ThreadState extends Thread {
    public void run() {
        try {
            Thread.sleep(1000);
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ThreadState t = new ThreadState();

        System.out.println(t.getState());   

        t.start();

        System.out.println(t.getState());   

        t.join();
		
        System.out.println(t.getState());   
		
        
    }
}