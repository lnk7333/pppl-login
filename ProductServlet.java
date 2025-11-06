import java.io.IOException;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ProductServlet")
public class ProductServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final String DB_URL = "jdbc:mysql://localhost:3306/login_jsp?serverTimezone=UTC";
    private final String DB_USER = "root";
    private final String DB_PASSWORD = ""; 
    
    // Semua request POST (Insert, Update)
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Cek Otorisasi: Hanya Admin yang Boleh Mengakses
        String userRole = (String) request.getSession().getAttribute("role");
        if (userRole == null || !userRole.equals("administrator")) {
            response.sendRedirect("welcome.jsp");
            return;
        }

        String action = request.getParameter("action");
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            
            if ("insert".equals(action)) {
                insertProduct(request, conn);
            } else if ("update".equals(action)) {
                updateProduct(request, conn);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        response.sendRedirect("admin_dashboard.jsp");
    }
    
    // Semua request GET (Delete)
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Cek Otorisasi
        String userRole = (String) request.getSession().getAttribute("role");
        if (userRole == null || !userRole.equals("administrator")) {
            response.sendRedirect("welcome.jsp");
            return;
        }

        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                deleteProduct(request, conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        response.sendRedirect("admin_dashboard.jsp");
    }

    private void insertProduct(HttpServletRequest request, Connection conn) throws SQLException {
        String sql = "INSERT INTO produk (nama, harga, stok) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, request.getParameter("nama"));
            ps.setInt(2, Integer.parseInt(request.getParameter("harga")));
            ps.setInt(3, Integer.parseInt(request.getParameter("stok")));
            ps.executeUpdate();
        }
    }

    private void updateProduct(HttpServletRequest request, Connection conn) throws SQLException {
        String sql = "UPDATE produk SET nama=?, harga=?, stok=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, request.getParameter("nama"));
            ps.setInt(2, Integer.parseInt(request.getParameter("harga")));
            ps.setInt(3, Integer.parseInt(request.getParameter("stok")));
            ps.setInt(4, Integer.parseInt(request.getParameter("id")));
            ps.executeUpdate();
        }
    }

    private void deleteProduct(HttpServletRequest request, Connection conn) throws SQLException {
        String sql = "DELETE FROM produk WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, Integer.parseInt(request.getParameter("id")));
            ps.executeUpdate();
        }
    }
}