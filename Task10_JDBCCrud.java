import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Task10_JDBCCrud {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college",
                "root",
                "MySQL@1234"
            );

            while (true) {

                System.out.println("\n1. Insert Student");
                System.out.println("2. Display Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                if (choice == 1) {

                    System.out.print("Enter GR No: ");
                    int grno = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    String sql = "INSERT INTO Student VALUES (?, ?, ?)";
                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, grno);
                    ps.setString(2, name);
                    ps.setInt(3, marks);

                    int rows = ps.executeUpdate();

                    System.out.println("Affected rows: " + rows);
                }

                else if (choice == 2) {

                    String sql = "SELECT * FROM Student";
                    PreparedStatement ps = con.prepareStatement(sql);

                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("grno") + " " +
                            rs.getString("name") + " " +
                            rs.getInt("marks")
                        );
                    }
                }

                else if (choice == 3) {

                    System.out.print("Enter GR No to update: ");
                    int grno = sc.nextInt();

                    System.out.print("Enter new marks: ");
                    int marks = sc.nextInt();

                    String sql = "UPDATE Student SET marks = ? WHERE grno = ?";
                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, marks);
                    ps.setInt(2, grno);

                    int rows = ps.executeUpdate();

                    System.out.println("Affected rows: " + rows);
                }

                else if (choice == 4) {

                    System.out.print("Enter GR No to delete: ");
                    int grno = sc.nextInt();

                    String sql = "DELETE FROM Student WHERE grno = ?";
                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, grno);

                    int rows = ps.executeUpdate();

                    System.out.println("Affected rows: " + rows);
                }

                else if (choice == 5) {
                    System.out.println("Program ended.");
                    break;
                }

                else {
                    System.out.println("Invalid choice.");
                }
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}