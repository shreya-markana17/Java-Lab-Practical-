class Employee {

    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {

    Manager(String name, double salary) {
        super(name, salary);
    }

    void display() {
        System.out.println("\nManager Details");
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Developer extends Employee {

    Developer(String name, double salary) {
        super(name, salary);
    }

    void display() {
        System.out.println("\nDeveloper Details");
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class Task3_EmployeeInheritance {

    public static void main(String[] args) {

        Manager m = new Manager("Rahul", 50000);
        Developer d = new Developer("Amit", 40000);

        m.display();
        d.display();
    }
}