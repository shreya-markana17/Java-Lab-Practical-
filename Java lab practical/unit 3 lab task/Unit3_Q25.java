public class Unit3_Q25 {
    public static void main(String[] args) {
        try {
            int a[] = {10, 20, 30};
            int b = 10 / 0;
            System.out.println(a[5]);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Exception");
        } catch (Exception e) {
            System.out.println("Other Exception");
        }
    }
}