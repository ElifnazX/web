<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<%
    HttpSession sess = request.getSession(false);
    Integer uid = (sess == null) ? null : (Integer) sess.getAttribute("kullaniciId");
%>
<html>
<head>
    <title>Sepetim</title>
    <meta charset="UTF-8">
    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background: #f1f2f6;
            margin: 0;
            padding: 0;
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


        .container {
            width: 85%;
            margin: 40px auto;
            background: #fff;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0 6px 20px rgba(0,0,0,0.1);
        }

        h1 {
            text-align: center;
            color: #2d3436;
            margin-bottom: 25px;
        }

        .empty {
            text-align: center;
            padding: 20px;
            background: #dfe6e9;
            border-radius: 8px;
            font-weight: bold;
            color: #636e72;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-bottom: 20px;
        }

        th {
            background: #0984e3;
            color: white;
            padding: 12px;
            text-align: center;
        }

        td {
            padding: 12px;
            text-align: center;
            border-bottom: 1px solid #dcdde1;
        }

        tr:hover td {
            background: #f9f9f9;
        }

        .total {
            text-align: right;
            font-size: 18px;
            font-weight: bold;
            margin-top: 15px;
        }

        .btn {
            display: inline-block;
            padding: 6px 12px;
            border-radius: 6px;
            color: white;
            text-decoration: none;
            font-weight: bold;
            border: none;
            cursor: pointer;
            transition: 0.3s;
        }

        .btn-add { background: #00b894; }
        .btn-add:hover { background: #55efc4; }

        .btn-remove { background: #d63031; }
        .btn-remove:hover { background: #ff7675; }

        .btn-continue { background: #0984e3; }
        .btn-continue:hover { background: #74b9ff; }

        .actions {
            text-align: center;
            margin-top: 25px;
        }

        img.book-img {
            width: 60px;
            border-radius: 6px;
        }

        form.inline { display: inline-block; margin: 0 2px; }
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
    <h1>🛒 Sepetim</h1>

    <c:if test="${empty urunler}">
        <div class="empty">Sepetiniz boş.</div>
    </c:if>

    <c:if test="${not empty urunler}">
        <table>
            <tr>
                <th>Resim</th>
                <th>Kitap Adı</th>
                <th>Yazar</th>
                <th>Fiyat</th>
                <th>Adet</th>
                <th>Toplam</th>
                <th>İşlem</th>
            </tr>
            <c:set var="genelToplam" value="0" scope="page"/>
            <c:forEach var="u" items="${urunler}">
                <tr>
                    <td><img class="book-img" src="${u.resim}" alt="${u.kitapAdi}" /></td>
                    <td>${u.kitapAdi}</td>
                    <td>${u.yazarAdi}</td>
                    <td>${u.fiyat} ₺</td>
                    <td>
                        <form class="inline" action="sepetAzalt" method="post">
                            <input type="hidden" name="kitapId" value="${u.kitapId}" />
                            <button type="submit" class="btn btn-remove">-</button>
                        </form>
                        ${u.adet}
                        <form class="inline" action="sepetArttir" method="post">
                            <input type="hidden" name="kitapId" value="${u.kitapId}" />
                            <button type="submit" class="btn btn-add">+</button>
                        </form>
                    </td>
                    <td>${u.toplamFiyat} ₺</td>
                    <td>
                        <form action="sepettenSil" method="post">
                            <input type="hidden" name="kitapId" value="${u.kitapId}" />
                            <button type="submit" class="btn btn-remove">Sil</button>
                        </form>
                    </td>
                    <c:set var="genelToplam" value="${genelToplam + u.toplamFiyat}" scope="page"/>
                </tr>
            </c:forEach>
        </table>

        <div class="total">Genel Toplam: ${genelToplam} ₺</div>

        <div class="actions">
            <a href="kitaplar" class="btn btn-continue">Alışverişe Devam Et</a>
            <a href="payment.jsp" class="btn btn-add">Satın Al</a>
        </div>
    </c:if>
</div>
</body>
</html>
