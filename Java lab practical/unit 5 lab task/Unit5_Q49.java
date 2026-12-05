import java.sql.*;

public class Unit5_Q49 {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521/FREE",
                "system",
                "YOUR_PASSWORD"
            );

            String query = "SELECT * FROM STUDENT WHERE MARKS >= ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 50);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("ID"));
                System.out.println("Name: " + rs.getString("NAME"));
                System.out.println("Marks: " + rs.getInt("MARKS"));
                System.out.println("------------------");
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}