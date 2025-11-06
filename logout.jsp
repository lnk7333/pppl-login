<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    // Mengakhiri sesi saat ini
    if (session != null) {
        session.invalidate(); // Menghancurkan sesi
    }
    
    // Redirect kembali ke halaman login setelah logout
    response.sendRedirect("login.jsp");
%>