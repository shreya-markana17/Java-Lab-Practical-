class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Thread is running using Runnable");
    }
}

public class Unit4_Q40 {
    public static void main(String[] args) {
        MyRunnable obj = new MyRunnable();

        Thread t = new Thread(obj);
        t.start();
    }
}