import java.sql.*;

public class Unit5_Q45 {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521/FREE",
                "system",
                "YOUR_PASSWORD"
            );

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM STUDENT");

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