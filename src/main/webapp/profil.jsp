<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%
    HttpSession sess = request.getSession(false);
    Integer uid = (sess == null) ? null : (Integer) sess.getAttribute("kullaniciId");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Profilim</title>
    <meta charset="UTF-8">
    <style>
        body { font-family: 'Poppins', sans-serif; background:#f1f2f6; }
          .navbar {
                    background: #2d3436;
                    color: white;
                    padding: 15px 20px;
                    display: flex;
                    justify-content: space-between;
                    align-items: center;
                }
                .navbar a, .navbar span {
                    color: white;
                    text-decoration: none;
                    margin-left: 15px;
                    font-weight: bold;
                }
                .navbar a:hover { text-decoration: underline; }

        .container { width: 50%; margin: 50px auto; background:#fff; padding:30px; border-radius:10px; box-shadow:0 5px 15px rgba(0,0,0,0.1); }

        label { font-weight:bold; display:block; margin-top:10px; }
        input { width:100%; padding:8px; margin:5px 0 15px; border:1px solid #ccc; border-radius:5px; }
        button { padding:10px 20px; border:none; border-radius:5px; background:#0984e3; color:white; cursor:pointer; }
        button:hover { background:#74b9ff; }
        .logout { background:#d63031; margin-top:10px; display:inline-block; }
    </style>
</head>
<body>
<!-- NAVBAR -->
<div class="navbar">
    <div>
        <% if (uid == null) { %>
            <span>👋 Hoşgeldiniz</span>
        <% } else { %>
            <span>👋 Hoşgeldin, <%= sess.getAttribute("kullaniciAd") %></span>
        <% } %>
        <a href="kitaplar">📚 Kitaplar</a>
        <a href="javascript:history.back()" class="btn btn-back">⬅️ Geri</a>
    </div>
    <div>
        <% if (uid == null) { %>
            <a href="register.jsp">📝 Kayıt Ol</a>
            <a href="login.jsp">🔑 Giriş Yap</a>
        <% } else { %>
            <a href="sepet">🛒 Sepetim</a>
            <a href="profil">👤 Profilim</a>
        <% } %>
    </div>
</div>

<div class="container">
    <h2>👤 Profilim</h2>

    <form action="profil-guncelle" method="post">
        <input type="hidden" name="kullaniciId" value="${kullanici.kullaniciId}" />

        <label>Ad Soyad</label>
        <input type="text" name="ad" value="${kullanici.ad}" required />

        <label>E-Posta</label>
        <input type="email" name="email" value="${kullanici.email}" required />

        <label>Adres</label>
        <input type="text" name="adres" value="${kullanici.adres}" />

        <label>Telefon</label>
        <input type="text" name="telefon" value="${kullanici.telefon}" />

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

