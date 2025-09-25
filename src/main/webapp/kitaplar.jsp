<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="org.example.model.Kitap" %>
<%@ page import="java.util.List" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    HttpSession sess = request.getSession(false);
    Integer uid = (sess == null) ? null : (Integer) sess.getAttribute("kullaniciId"); // düzeltildi
    List<Kitap> kitaplar = (List<Kitap>) request.getAttribute("kitaplar");
%>


<!DOCTYPE html>
<html>
<head>
    <title>Kitap Listesi</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f1f2f6; margin:0; padding:0; }
        .navbar { background: #2d3436; color:white; padding:15px 20px; display:flex; justify-content:space-between; }
        .navbar a { color:white; text-decoration:none; margin-left:15px; font-weight:bold; }
        .navbar a:hover { text-decoration:underline; }
        .search-container { margin:20px auto; width:80%; text-align:center; }
        .search-container input, .search-container select, .search-container button { padding:10px; margin:5px; border-radius:8px; border:1px solid #ccc; }
        .search-container button { background:#0984e3; color:yellow; cursor:pointer; transition:0.3s; }
        .search-container button:hover { background:#74b9ff; }
        .kitap-container { display:flex; flex-wrap:wrap; justify-content:center; gap:25px; padding:20px; }
        .kitap-card { background:white; border-radius:12px; box-shadow:0 4px 15px rgba(0,0,0,0.1); width:220px; padding:15px; text-align:center; transition: transform 0.2s; }
        .kitap-card:hover { transform:translateY(-5px); }
        .kitap-card img { width:160px; height:220px; object-fit:cover; border-radius:8px; margin-bottom:10px; }
        .kitap-card h3 { font-size:18px; margin:10px 0 5px; color:#2d3436; }
        .kitap-card p { margin:3px 0; color:#636e72; }
        .kitap-card b { color:#d63031; font-size:16px; }
        .btn-sepet { background:#00b894; color:white; padding:8px 12px; border:none; border-radius:8px; cursor:pointer; margin-top:10px; transition:0.3s; }
        .btn-sepet:hover { background:#55efc4; }
        .toast {visibility: hidden; min-width: 250px;margin-bottom: 20px; background-color: #2ecc71; color: #fff; text-align: center; border-radius: 8px;  padding: 14px;  position: fixed;  z-index: 9999; right: 20px; bottom: 20px;  font-size: 16px; box-shadow: 0 4px 10px rgba(0,0,0,0.2); opacity: 0; transition: opacity 0.5s, bottom 0.5s;}
        .toast.show {visibility: visible;  opacity: 1;  bottom: 40px; /* biraz yukarı kayar */}
    </style>
</head>
<body>

<div class="navbar">
    <div>
        <% if (uid == null) { %>
                    <span>Hoşgeldiniz 👋 </span>
                <% } else { %>
                    <span>👋  Hoşgeldin, <%= sess.getAttribute("kullaniciAd") %> </span>
                <% } %>
                <a href="kitaplar">📚 Kitaplar</a>
    </div>
    <div>
        <% if (uid == null) { %>
            <a href="register.jsp">📝 Kayıt Ol</a>
            <a href="login.jsp">🔑 Giriş Yap</a>
        <% } else { %>
            <a href="sepet"> 🛒 Sepetim</a>
            <a href="profil">👤 Profilim</a>
        <% } %>
    </div>
</div>

<div class="search-container">
    <form action="kitaplar" method="get">
        <input type="text" name="keyword" placeholder="Kitap veya yazar ara..." />
        <select name="kategori">
            <option value="">Tüm Kategoriler</option>
            <c:forEach var="kat" items="${kategoriler}">
                <option value="${kat}">${kat}</option>
            </c:forEach>
        </select>
        <button type="submit">Ara</button>
    </form>
</div>

<div class="kitap-container">
    <c:if test="${empty kitaplar}">
        <p>Kitap bulunamadı.</p>
    </c:if>

    <c:forEach var="k" items="${kitaplar}">
        <div class="kitap-card">
            <img src="${k.resimUrl}" alt="${k.kitapAdi}" />
            <h3>${k.kitapAdi}</h3>
            <p>Yazar: ${k.yazarAd}</p>
            <p>Kategori: ${k.kategori}</p>
            <b>${k.fiyat} ₺</b>
            <!-- Sepete ekle butonu -->
            <c:if test="${not empty sessionScope.kullaniciId}">
                <form action="sepet-ekle" method="post">
                    <input type="hidden" name="kitapId" value="${k.kitapId}" />
                    <button type="button" class="btn-sepet" onclick="sepeteEkle(${k.kitapId})">Sepete Ekle</button>

                </form>
            </c:if>
        </div>
    </c:forEach>
    <script>
    function showToast(message) {
        const toast = document.getElementById("toast");
        toast.textContent = message;
        toast.className = "toast show";

        setTimeout(() => {
            toast.className = toast.className.replace("show", "");
        }, 3000); // 3 saniye sonra kaybolur
    }

    function sepeteEkle(kitapId) {
        fetch("sepet-ekle", {
            method: "POST",
            headers: { "Content-Type": "application/x-www-form-urlencoded" },
            body: "kitapId=" + kitapId
        })
        .then(response => response.text())
        .then(data => {
            showToast("Kitap sepete eklendi ✅");
        })
        .catch(error => {
            showToast("Bir hata oluştu ❌");
            console.error("Hata:", error);
        });
    }
    </script>
</div>

<div id="toast">Kitap sepete eklendi ✅</div>

</body>
</html>










