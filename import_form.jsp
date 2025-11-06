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
    <title>Import Produk CSV</title>
</head>
<body>
    <h1>Import Data Produk (CSV)</h1>
    
    <% 
        String msg = (String) request.getAttribute("message");
        if (msg != null) {
            out.println("<p style='color: green;'>Status: " + msg + "</p>");
        }
    %>

    <p>Format CSV yang diterima: Nama Produk,Harga,Stok (tanpa ID)</p>
    
    <form action="ImportServlet" method="post" enctype="multipart/form-data">
        Pilih File CSV: <input type="file" name="csvFile" accept=".csv" required><br><br>
        <input type="submit" value="Upload & Import">
    </form>
    <br>
    <a href="admin_dashboard.jsp">Kembali</a>
</body>
</html>