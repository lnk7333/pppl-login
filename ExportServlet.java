import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ExportServlet")
public class ExportServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final String DB_URL = "jdbc:mysql://localhost:3306/login_jsp?serverTimezone=UTC";
    private final String DB_USER = "root";
    private final String DB_PASSWORD = ""; 

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Cek Otorisasi
        String userRole = (String) request.getSession().getAttribute("role");
        if (userRole == null || !userRole.equals("administrator")) {
            response.sendRedirect("welcome.jsp");
            return;
        }
        
        // 1. Set Header HTTP untuk Download CSV
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=\"produk_export.csv\"");

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT id, nama, harga, stok FROM produk");
             PrintWriter writer = response.getWriter()) {

            // 2. Tulis Header CSV
            writer.println("ID,Nama Produk,Harga,Stok");

            // 3. Tulis Data
            while (rs.next()) {
                writer.printf("%d,\"%s\",%d,%d%n",
                              rs.getInt("id"),
                              rs.getString("nama"),
                              rs.getInt("harga"),
                              rs.getInt("stok"));
            }

        } catch (Exception e) {
            response.setContentType("text/html"); // Ganti ContentType jika terjadi error
            response.getWriter().println("Terjadi kesalahan saat mengekspor data: " + e.getMessage());
            e.printStackTrace();
        }
    }
}