import java.sql.Connection;
import java.sql.DriverManager;

public class TestDB {
    public static void main(String[] args) {
        try {
            // MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connection URL (agar database ka naam 'login_db' hai)
            String url = "jdbc:mysql://localhost:3306/login_db";
            String user = "root";
            String pass = ""; // agar password nahi set kiya hai to blank chhod do

            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("✅ Database connected successfully!");

            con.close();
        } catch (Exception e) {
            System.out.println("❌ Database not connected:");
            e.printStackTrace();
        }
    }
}
