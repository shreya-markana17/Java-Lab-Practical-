public class Unit3_Q27 {

    static void check() throws Exception {
        throw new Exception("This is an exception");
    }

    public static void main(String[] args) {
        try {
            check();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}