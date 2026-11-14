import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    int[] marks;
    static String college = "Marwadi University";

    Student(String name, int rollNo, int[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    int total() {
        int sum = 0;

        for (int i = 0; i < marks.length; i++) {
            sum = sum + marks[i];
        }

        return sum;
    }

    double percentage() {
        return total() / 5.0;
    }

    void display() {
        System.out.println("\nStudent Details");
        System.out.println("College: " + college);
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Total Marks: " + total());
        System.out.println("Percentage: " + percentage() + "%");
    }
}

public class Task2_StudentManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter roll number: ");
        int rollNo = sc.nextInt();

        int[] marks = new int[5];

        System.out.println("Enter marks of 5 subjects:");

        for (int i = 0; i < 5; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        Student s = new Student(name, rollNo, marks);

        s.display();

        sc.close();
    }
}