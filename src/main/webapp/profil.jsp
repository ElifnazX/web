<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="org.example.model.Kullanici" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%
    HttpSession session = request.getSession(false);
    if(session == null || session.getAttribute("kullanici") == null){
        response.sendRedirect("login.jsp");
        return;
    }

    Kullanici k = (Kullanici) session.getAttribute("kullanici");
%>

<html>
<head>
    <title>Profilim</title>
    <style>
        body { font-family: 'Poppins', sans-serif; background:#f1f2f6; }
        .container { width: 50%; margin: 50px auto; background:#fff; padding:30px; border-radius:10px; box-shadow:0 5px 15px rgba(0,0,0,0.1); }
        input[type=text], input[type=password], input[type=email] { width:100%; padding:10px; margin:5px 0 15px 0; border-radius:5px; border:1px solid #ccc; }
        button { padding:10px 20px; border:none; border-radius:5px; background:#0984e3; color:white; cursor:pointer; }
        button:hover { background:#74b9ff; }
        .logout { background:#d63031; margin-top:10px; display:inline-block; }
    </style>
</head>
<body>
<div class="container">
    <h2>Profilim</h2>

    <form action="profil-guncelle" method="post">
        <input type="hidden" name="kullaniciId" value="<%= k.getKullaniciId() %>" />

        <label>Ad Soyad</label>
        <input type="text" name="ad" value="<%= k.getAd() %>" required />

        <label>E-Posta</label>
        <input type="email" name="email" value="<%= k.getEmail() %>" required />

        <label>Adres</label>
        <input type="text" name="adres" value="<%= k.getAdres() %>" />

        <label>Telefon</label>
        <input type="text" name="telefon" value="<%= k.getTelefon() %>" />

        <label>Yeni Şifre</label>
        <input type="password" name="sifre" placeholder="Yeni şifre" />

        <button type="submit">Güncelle</button>
    </form>

    <form action="logout" method="post">
        <button class="logout">Çıkış Yap</button>
    </form>

    <c:if test="${param.success != null}">
        <p style="color:green;">Profil başarıyla güncellendi!</p>
    </c:if>
    <c:if test="${param.error != null}">
        <p style="color:red;">Bir hata oluştu. Tekrar deneyin.</p>
    </c:if>
</div>
</body>
</html>
