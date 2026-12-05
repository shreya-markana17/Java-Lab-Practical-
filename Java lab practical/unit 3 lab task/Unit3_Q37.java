import java.util.Calendar;

public class Unit3_Q37 {
    public static void main(String[] args) {
        Calendar c = Calendar.getInstance();

        System.out.println("Current Date: " + c.getTime());

        c.add(Calendar.DATE, 5);
        System.out.println("After Adding 5 Days: " + c.getTime());

        c.add(Calendar.MONTH, 2);
        System.out.println("After Adding 2 Months: " + c.getTime());

        c.add(Calendar.DATE, -3);
        System.out.println("After Subtracting 3 Days: " + c.getTime());

        c.add(Calendar.MONTH, -1);
        System.out.println("After Subtracting 1 Month: " + c.getTime());
    }
}