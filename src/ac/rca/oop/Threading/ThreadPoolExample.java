package ac.rca.oop.Threading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Task implements Runnable {
    public void run() {
        System.out.println("Hello"); // Do something!
    }
}

public class ThreadPoolExample {
    public static int c = 0;

    public static void main(String[] args) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        for (int i = 0; i < 10; i++) {
            pool.execute(new Task());
        }
        pool.shutdown();
    }
}
