

class Parent {
    void show() {
        System.out.println("Parent class method");
    }
}

class Child extends Parent {
    @Override
    void show() {
        System.out.println("Child class method");
    }
}

public class Unit2_Q19 {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.show();
    }
}
