import java.sql.*;

public class Unit5_Q48 {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521/FREE",
                "system",
                "YOUR_PASSWORD"
            );

            String query = "INSERT INTO STUDENT VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 102);
            ps.setString(2, "Rahul");
            ps.setInt(3, 90);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Record Inserted Successfully");
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}