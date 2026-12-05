import java.sql.*;

public class Unit5_Q44 {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521/FREE",
                "system",
                "YOUR_PASSWORD"
            );

            Statement st = con.createStatement();

            String query = "INSERT INTO STUDENT VALUES (101, 'Shreya', 85)";

            int result = st.executeUpdate(query);

            if (result > 0) {
                System.out.println("Record Inserted Successfully");
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}