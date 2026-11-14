class NumberThread extends Thread {

    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Number: " + i);
        }
    }
}

class AlphabetThread extends Thread {

    public void run() {
        for (char ch = 'A'; ch <= 'J'; ch++) {
            System.out.println("Alphabet: " + ch);
        }
    }
}

public class Task7_TwoThreadTask {

    public static void main(String[] args) {

        NumberThread t1 = new NumberThread();
        AlphabetThread t2 = new AlphabetThread();

        t1.setName("Number Thread");
        t2.setName("Alphabet Thread");

        t1.setPriority(5);
        t2.setPriority(5);

        t1.start();
        t2.start();
    }
}