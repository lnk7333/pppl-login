<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<% 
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
    <title>Tambah Produk</title>
</head>
<body>
    <h1>Tambah Produk Baru</h1>
    
    <form action="ProductServlet" method="post">
        <input type="hidden" name="action" value="insert">
        Nama Produk: <input type="text" name="nama" required><br><br>
        Harga: <input type="number" name="harga" required><br><br>
        Stok: <input type="number" name="stok" required><br><br>
        <input type="submit" value="Simpan">
    </form>
    <br>
    <a href="admin_dashboard.jsp">Batal</a>
</body>
</html>