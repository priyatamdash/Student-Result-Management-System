import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();
        if (conn != null) {
            System.out.println("Database connected successfully!");

            try {
                String sql = "INSERT INTO students (name, email) VALUES (?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, "Jubraj Panigrahi");
                stmt.setString(2, "jubraj@example.com");
                stmt.executeUpdate();
                System.out.println("Student inserted!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
