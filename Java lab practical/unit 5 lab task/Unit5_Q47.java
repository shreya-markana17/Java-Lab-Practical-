import java.sql.*;

public class Unit5_Q47 {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521/FREE",
                "system",
                "YOUR_PASSWORD"
            );

            Statement st = con.createStatement();

            String query = "DELETE FROM STUDENT WHERE ID = 101";

            int result = st.executeUpdate(query);

            if (result > 0) {
                System.out.println("Record Deleted Successfully");
            } else {
                System.out.println("Record Not Found");
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}