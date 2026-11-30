package ac.rca.oop.Threading;

class PersonThread extends Thread {
    public void run() {
        System.out.println("Hello from a thread!");
    }
}

public class ExtendingThread {
    public static void main(String[] args) {
        PersonThread person = new PersonThread();
        person.start();
    }
}
