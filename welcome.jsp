<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Selamat Datang</title>
</head>
<body>
    <%
        // Ambil data sesi
        String username = (String) session.getAttribute("username");
        String userRole = (String) session.getAttribute("role"); // AMBIL ROLE
        
        if (username == null || userRole == null) {
            response.sendRedirect("login.jsp"); 
            return;
        }
    %>
    
    <h1>Selamat Datang, <%= username %>!</h1>
    <p>Status Anda: <b><%= userRole.toUpperCase() %></b></p>
    <p>Anda berhasil terhubung ke database login_jsp.</p>

    <% if ("administrator".equals(userRole)) { %> 
        <hr>
        <h3>Menu Administrator</h3>
        <p><a href="admin_dashboard.jsp">Kelola Data Produk (CRUD)</a></p>
        <p><a href="import_form.jsp">Import Data (CSV)</a></p>
        <p><a href="ExportServlet">Export Data (CSV)</a></p>
    <% } %>

    <hr>
    <p><a href="logout.jsp">Logout</a></p>
</body>
</html>