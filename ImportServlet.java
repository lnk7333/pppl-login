import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig; // WAJIB
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ImportServlet")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, // 1MB
                 maxFileSize = 1024 * 1024 * 5, // 5MB
                 maxRequestSize = 1024 * 1024 * 10) // 10MB
public class ImportServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final String DB_URL = "jdbc:mysql://localhost:3306/login_jsp?serverTimezone=UTC";
    private final String DB_USER = "root";
    private final String DB_PASSWORD = ""; 

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Cek Otorisasi
        String userRole = (String) request.getSession().getAttribute("role");
        if (userRole == null || !userRole.equals("administrator")) {
            response.sendRedirect("welcome.jsp");
            return;
        }

        Part filePart = request.getPart("csvFile"); // Ambil file dari form
        int successCount = 0;
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            // Gunakan BufferedReader untuk membaca file
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(filePart.getInputStream()))) {
                String line;
                String sql = "INSERT INTO produk (nama, harga, stok) VALUES (?, ?, ?)";
                conn.setAutoCommit(false); // Mulai transaksi
                
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    while ((line = reader.readLine()) != null) {
                        String[] data = line.split(","); // Asumsi CSV dipisahkan koma
                        if (data.length == 3) {
                            ps.setString(1, data[0].trim());
                            ps.setInt(2, Integer.parseInt(data[1].trim()));
                            ps.setInt(3, Integer.parseInt(data[2].trim()));
                            ps.addBatch(); // Tambahkan ke batch
                            successCount++;
                        }
                    }
                    ps.executeBatch(); // Eksekusi semua insert
                    conn.commit(); // Commit transaksi
                }
            }
        } catch (Exception e) {
            request.setAttribute("message", "Gagal import: " + e.getMessage());
            response.sendRedirect("import_form.jsp");
            return;
        }

        request.setAttribute("message", "Import Berhasil! " + successCount + " baris ditambahkan.");
        request.getRequestDispatcher("import_form.jsp").forward(request, response);
    }
}