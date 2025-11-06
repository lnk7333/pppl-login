<%@ page import="java.sql.*" %>
<% 
    String userRole = (String) session.getAttribute("role");
    if (userRole == null || !userRole.equals("administrator")) {
        response.sendRedirect("welcome.jsp"); 
        return;
    }
    
    int id = Integer.parseInt(request.getParameter("id"));
    String nama = "", harga = "", stok = "";
    
    String url = "jdbc:mysql://localhost:3306/login_jsp?serverTimezone=UTC";
    String user = "root";
    String password = ""; 
    
    String sql = "SELECT nama, harga, stok FROM produk WHERE id = ?";
    try (Connection conn = DriverManager.getConnection(url, user, password);
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setInt(1, id);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                nama = rs.getString("nama");
                harga = String.valueOf(rs.getInt("harga"));
                stok = String.valueOf(rs.getInt("stok"));
            }
        }
    } catch (Exception e) {
        // Handle error
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Produk</title>
</head>
<body>
    <h1>Edit Produk: <%= nama %></h1>
    
    <form action="ProductServlet" method="post">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="id" value="<%= id %>">
        
        Nama Produk: <input type="text" name="nama" value="<%= nama %>" required><br><br>
        Harga: <input type="number" name="harga" value="<%= harga %>" required><br><br>
        Stok: <input type="number" name="stok" value="<%= stok %>" required><br><br>
        <input type="submit" value="Update">
    </form>
    <br>
    <a href="admin_dashboard.jsp">Batal</a>
</body>
</html>