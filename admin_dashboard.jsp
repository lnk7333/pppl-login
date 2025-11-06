<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%
    // KODE OTORISASI: Pastikan sudah login DAN role adalah administrator
    String userRole = (String) session.getAttribute("role");
    if (userRole == null || !userRole.equals("administrator")) {
        response.sendRedirect("welcome.jsp"); 
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard Admin (Produk)</title>
</head>
<body>
    <h1>Kelola Data Produk</h1>
    
    <p><a href="add_produk.jsp">➕ Tambah Data Baru</a></p>
    
    <%
        // Kredensial DB
        String url = "jdbc:mysql://localhost:3306/login_jsp?serverTimezone=UTC";
        String user = "root";
        String password = ""; 
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM produk")) {
    %>
        <table border="1" cellpadding="5">
            <tr><th>ID</th><th>Nama Produk</th><th>Harga</th><th>Stok</th><th>Aksi</th></tr>
            <% while (rs.next()) { %>
                <tr>
                    <td><%= rs.getInt("id") %></td>
                    <td><%= rs.getString("nama") %></td>
                    <td>Rp <%= String.format("%,d", rs.getInt("harga")) %></td>
                    <td><%= rs.getInt("stok") %></td>
                    <td>
                        <a href="edit_produk.jsp?id=<%= rs.getInt("id") %>">Edit</a> |
                        <a href="ProductServlet?action=delete&id=<%= rs.getInt("id") %>" 
                           onclick="return confirm('Yakin hapus produk <%= rs.getString("nama") %>?');">Hapus</a>
                    </td>
                </tr>
            <% } %>
        </table>
    <%
        } catch (Exception e) {
            out.println("<p style='color: red;'>Kesalahan database: " + e.getMessage() + "</p>");
        }
    %>
    <br>
    <a href="welcome.jsp">Kembali</a> | <a href="logout.jsp">Logout</a>
</body>
</html>