package ac.rca.oop.Threading;

class CallmeSync {
    synchronized void call(String message) {
        System.out.print("[" + message);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }
        System.out.println("]");
    }
}

class CallerSync implements Runnable {
    String msg;
    CallmeSync target;
    Thread t;

    public CallerSync(CallmeSync targ, String s) {
        target = targ;
        msg = s;
        t = new Thread(this);
    }

    public void run() {
        target.call(msg);
    }
}

public class TEST {
    public static void main(String[] args) {
        CallmeSync target = new CallmeSync();
        CallerSync obj1 = new CallerSync(target, "Hello");
        CallerSync obj2 = new CallerSync(target, "synchronised");
        CallerSync obj3 = new CallerSync(target, "World");
        obj1.t.start();
        obj2.t.start();
        obj3.t.start();
        try {
            obj1.t.join();
            obj2.t.join();
            obj3.t.join();
        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }
    }
}
