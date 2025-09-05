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
    <title>Giriş Yap</title>
    <style>
        body {
            font-family: 'Arial', sans-serif;
            background: #f1f2f6;
            margin: 0;
            display: flex;
            flex-direction: column;
            min-height: 100vh;
        }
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

        .content {
            flex: 1;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .login-container {
            background: #fff;
            padding: 40px 30px;
            border-radius: 12px;
            box-shadow: 0 8px 20px rgba(0,0,0,0.15);
            width: 350px;
            text-align: center;
        }
        h2 {
            margin-bottom: 25px;
            color: #2d3436;
        }
        input[type="email"], input[type="password"] {
            width: 100%;
            padding: 12px;
            margin: 10px 0;
            border-radius: 8px;
            border: 1px solid #ccc;
            font-size: 14px;
        }
        button {
            width: 100%;
            padding: 12px;
            margin-top: 15px;
            border: none;
            border-radius: 8px;
            background-color: #0984e3;
            color: white;
            font-size: 16px;
            cursor: pointer;
            transition: 0.3s;
        }
        button:hover { background-color: #74b9ff; }
        .hata { color: #d63031; margin-top: 10px; font-size: 14px; }
        .register-link { margin-top: 15px; display: block; font-size: 14px; }
        .register-link a { color: #0984e3; text-decoration: none; font-weight: bold; }
        .register-link a:hover { text-decoration: underline; }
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


<!-- SAYFA İÇERİĞİ -->
<div class="content">
    <div class="login-container">
        <h2>Giriş Yap</h2>
        <form action="${pageContext.request.contextPath}/login" method="post">
            <input type="email" name="email" placeholder="Email" required />
            <input type="password" name="sifre" placeholder="Şifre" required />
            <button type="submit">Giriş</button>
        </form>
        <c:if test="${not empty hata}">
            <p class="hata">${hata}</p>
        </c:if>
        <span class="register-link">Hesabınız yok mu? <a href="register.jsp">Kayıt Ol</a></span>
    </div>
</div>
</body>
</html>




