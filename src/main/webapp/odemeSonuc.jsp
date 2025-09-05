<%@ page contentType="text/html; charset=UTF-8" %>
<%
    String msg = (String) session.getAttribute("paymentMessage");
    if (msg == null) msg = "Ödeme sonucu alınamadı.";
%>
<h2><%= msg %></h2>
<a href="kitaplar.jsp">Alışverişe devam et</a>
