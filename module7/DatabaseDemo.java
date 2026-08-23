import java.sql.*; 
 
public class DatabaseDemo { 
  public static void main(String[] args) throws SQLException { 
 
    // Connection string: protocol, host, port, database name 
    String url = "jdbc:postgresql://localhost:5432/bootcamp"; 
    String user = "admin"; 
    String pass = "password"; 
 
    try (Connection conn = DriverManager.getConnection(url, user, pass)) { 
 
      // Prepared statement: ? is a parameter placeholder 
      String sql = "SELECT s.name, c.title, e.grade " + 
             "FROM students s " + 
             "JOIN enrollments e ON s.student_id = e.student_id " + 
             "JOIN courses c ON e.course_id = c.course_id " + 
             "WHERE s.program = ?"; 
 
      PreparedStatement stmt = conn.prepareStatement(sql); 
      stmt.setString(1, "OMCS");  // bind the parameter 
 
      ResultSet rs = stmt.executeQuery(); 
 
      while (rs.next()) { 
        System.out.printf("%-20s %-30s %s%n", 
          rs.getString("name"), 
          rs.getString("title"), 
          rs.getString("grade")); 
      } 
    } 
  } 
} 