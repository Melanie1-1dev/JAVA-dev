package ac.rca.oop.Threading;

class PersonLoop implements Runnable {
    public void run() {
        System.out.println("Hello from a thread!");
        String name = Thread.currentThread().getName();
        try {
            for (int i = 5; i > 0; i--) {
                System.out.println("Child Thread" + i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }
        System.out.println(name + "exiting");
    }
}

public class RunnableLoop {
    public static void main(String[] args) {
        Thread thread = new Thread(new PersonLoop());
        thread.start();
        try {
            for (int i = 5; i > 0; i--) {
                System.out.println("Main Thread:" + i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }
        System.out.println("Main thread exiting");
    }
}
