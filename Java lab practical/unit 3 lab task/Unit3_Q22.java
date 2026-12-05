public class Unit3_Q22 {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int c = a / b;
            System.out.println("Result: " + c);
        } catch (Exception e) {
            System.out.println("Exception: " + e);
        }

        System.out.println("Program continues...");
    }
}