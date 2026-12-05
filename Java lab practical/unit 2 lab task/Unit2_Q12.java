
interface A {
    void show();
}

interface B extends A {
    void display();
}

class Demo implements B {
    public void show() {
        System.out.println("Interface A");
    }

    public void display() {
        System.out.println("Interface B");
    }
}

public class Unit2_Q12 {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.show();
        obj.display();
    }
}
