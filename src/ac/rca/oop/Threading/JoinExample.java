package ac.rca.oop.Threading;

class WorkerThread extends Thread {
    public void run() {
        JoinExample.c = 5;
    }
}

public class JoinExample {
    public static int c = 0;

    public static void main(String[] args) throws InterruptedException {
        System.out.print(c);
        Thread t = new Thread(new WorkerThread());
        t.start();
        System.out.print(c);
        t.join();
        System.out.print(c);
    }
}
