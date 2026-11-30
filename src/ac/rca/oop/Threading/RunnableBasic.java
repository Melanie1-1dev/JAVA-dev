package ac.rca.oop.Threading;

class Person implements Runnable {
    public void run() {
        System.out.println("Hello from a thread!");
    }
}

public class RunnableBasic {
    public static void main(String[] args) {
        Thread thread = new Thread(new Person());
        // (new Thread(new Person())).start();
        thread.start();
    }
}
