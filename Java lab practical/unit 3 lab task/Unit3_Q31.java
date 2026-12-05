public class Unit3_Q31 {

    class Inner {
        void display() {
            System.out.println("This is Inner Class");
        }
    }

    public static void main(String[] args) {
        Unit3_Q31 obj = new Unit3_Q31();
        Unit3_Q31.Inner in = obj.new Inner();

        in.display();
    }
}