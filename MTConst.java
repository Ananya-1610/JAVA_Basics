class MTConst extends Thread {

    String name;

    // Constructor
    MTConst(String name) {
        this.name = name;
    }

    public void run() {
        for(int i = 1; i <= 3; i++) {
            System.out.println(name + " : " + i);
        }
    }

    public static void main(String[] args) {

        MTConst t1 = new MTConst("Thread 1");
        MTConst t2 = new MTConst("Thread 2");

        t1.start();
        t2.start();
    }
}