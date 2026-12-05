import java.util.GregorianCalendar;

public class Unit3_Q38 {
    public static void main(String[] args) {
        GregorianCalendar c = new GregorianCalendar();

        System.out.println("Year: " + c.get(GregorianCalendar.YEAR));
        System.out.println("Month: " + (c.get(GregorianCalendar.MONTH) + 1));
        System.out.println("Date: " + c.get(GregorianCalendar.DATE));

        if (c.isLeapYear(c.get(GregorianCalendar.YEAR))) {
            System.out.println("This is a Leap Year");
        } else {
            System.out.println("This is not a Leap Year");
        }
    }
}