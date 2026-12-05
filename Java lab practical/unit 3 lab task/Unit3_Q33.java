public class Unit3_Q33 {

    void display() {
        class Local {
            void show() {
                System.out.println("This is Local Inner Class");
            }
        }

        Local obj = new Local();
        obj.show();
    }

    public static void main(String[] args) {
        Unit3_Q33 obj = new Unit3_Q33();
        obj.display();
    }
}