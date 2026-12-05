public class Unit3_Q34 {

    interface Message {
        void display();
    }

    public static void main(String[] args) {
        Message obj = new Message() {
            public void display() {
                System.out.println("This is Nested Interface");
            }
        };

        obj.display();
    }
}