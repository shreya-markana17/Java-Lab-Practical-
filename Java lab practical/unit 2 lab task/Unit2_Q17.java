
interface Printable {
    void print();
}

class Student implements Printable {
    public void print() {
        System.out.println("Student Details");
        System.out.println("Name: Shreya");
        System.out.println("Course: BCA");
    }
}

public class Unit2_Q17 {
    public static void main(String[] args) {
        Student s = new Student();
        s.print();
    }
}
