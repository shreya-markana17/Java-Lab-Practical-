public class Unit3_Q32 {

    static class Inner {
        void display() {
            System.out.println("This is Static Inner Class");
        }
    }

    public static void main(String[] args) {
        Inner obj = new Inner();
        obj.display();
    }
}