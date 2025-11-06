import java.io.IOException;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/login") 
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final String DB_URL = "jdbc:mysql://localhost:3306/login_jsp?serverTimezone=UTC";
    private final String DB_USER = "root";
    private final String DB_PASSWORD = ""; 

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String inputUsername = request.getParameter("username");
        String inputPassword = request.getParameter("password");
        boolean loginSuccess = false;
        String userRole = null; // Deklarasi untuk menyimpan role

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            request.setAttribute("errorMessage", "Driver database tidak ditemukan.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        // UBAH: Ambil 'role' dari database
        String sql = "SELECT username, role FROM users WHERE username = ? AND password = ?"; 
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, inputUsername);
            ps.setString(2, inputPassword);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    loginSuccess = true;
                    userRole = rs.getString("role"); // AMBIL NILAI ROLE
                }
            }
        } catch (SQLException e) {
            request.setAttribute("errorMessage", "Kesalahan koneksi database: " + e.getMessage());
        }

        if (loginSuccess) {
            HttpSession session = request.getSession();
            session.setAttribute("username", inputUsername);
            session.setAttribute("role", userRole); // SIMPAN ROLE DI SESSION
            response.sendRedirect("welcome.jsp");
        } else {
            request.setAttribute("errorMessage", "Username atau Password salah!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}