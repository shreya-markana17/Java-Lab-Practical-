import java.sql.*;

public class Unit5_Q50 {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521/FREE",
                "system",
                "YOUR_PASSWORD"
            );

            String updateQuery =
                "UPDATE STUDENT SET MARKS = ? WHERE ID = ?";

            PreparedStatement ps1 = con.prepareStatement(updateQuery);

            ps1.setInt(1, 95);
            ps1.setInt(2, 102);

            int update = ps1.executeUpdate();

            if (update > 0) {
                System.out.println("Record Updated Successfully");
            }

            String deleteQuery = "DELETE FROM STUDENT WHERE ID = ?";

            PreparedStatement ps2 = con.prepareStatement(deleteQuery);

            ps2.setInt(1, 102);

            int delete = ps2.executeUpdate();

            if (delete > 0) {
                System.out.println("Record Deleted Successfully");
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}