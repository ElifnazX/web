<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%
    HttpSession sess = request.getSession(false);
    Integer uid = (sess == null) ? null : (Integer) sess.getAttribute("kullaniciId");
%>
<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <title>Kayıt Ol</title>
    <style>
        body {
            font-family: 'Arial', sans-serif;
            background: #f1f2f6;
            display: flex;
            flex-direction: column;
            align-items: center;
            min-height: 100vh;
            margin: 0;
        }
        .navbar {
            width: 100%;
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

        .register-container {
            background: #fff;
            padding: 40px 30px;
            border-radius: 12px;
            box-shadow: 0 8px 20px rgba(0,0,0,0.15);
            width: 400px;
            text-align: center;
            margin-top: 50px;
        }
        h2 { margin-bottom: 25px; color: #2d3436; }
        input[type="text"], input[type="email"], input[type="password"], textarea {
            width: 100%;
            padding: 12px;
            margin: 10px 0;
            border-radius: 8px;
            border: 1px solid #ccc;
            font-size: 14px;
        }
        textarea { resize: vertical; height: 60px; }
        button {
            width: 100%;
            padding: 12px;
            margin-top: 15px;
            border: none;
            border-radius: 8px;
            background-color: #00b894;
            color: white;
            font-size: 16px;
            cursor: pointer;
            transition: 0.3s;
        }
        button:hover { background-color: #55efc4; }
        .hata { color: #d63031; margin-top: 10px; font-size: 14px; }
        .login-link { margin-top: 15px; display: block; font-size: 14px; }
        .login-link a { color: #0984e3; text-decoration: none; font-weight: bold; }
        .login-link a:hover { text-decoration: underline; }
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
            <a href="login.jsp">🔑 Giriş Yap  </a>
        <% } else { %>
            <a href="sepet">🛒 Sepetim</a>
            <a href="profil">👤 Profilim</a>
        <% } %>
    </div>
</div>

<!-- KAYIT FORMU -->
<div class="register-container">
    <h2>Kayıt Ol</h2>
    <form action="${pageContext.request.contextPath}/register" method="post">
        <input type="text" name="ad" placeholder="Adınız" required />
        <input type="email" name="email" placeholder="Email" required />
        <input type="password" name="sifre" placeholder="Şifre" required />
        <textarea name="adres" placeholder="Adres"></textarea>
        <input type="text" name="telefon" placeholder="Telefon" />

        <button type="submit">Kayıt Ol</button>
    </form>

    <c:if test="${not empty hata}">
        <p class="hata">${hata}</p>
    </c:if>

    <span class="login-link">Zaten hesabınız var mı? <a href="login.jsp">Giriş Yap</a></span>
</div>

</body>
</html>
