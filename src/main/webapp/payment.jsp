<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ödeme Sayfası</title>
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
            max-width: 500px;
            margin: 40px auto;
            background: #fff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 6px 20px rgba(0,0,0,0.1);
        }

        h1 {
            text-align: center;
            color: #2d3436;
            margin-bottom: 25px;
        }

        .form-group {
            margin-bottom: 18px;
        }

        label {
            display: block;
            margin-bottom: 6px;
            font-weight: bold;
            color: #2d3436;
        }

        input {
            width: 100%;
            padding: 12px;
            border: 1px solid #dcdde1;
            border-radius: 8px;
            font-size: 14px;
            transition: border 0.3s;
        }

        input:focus {
            border-color: #0984e3;
            outline: none;
        }

        .row {
            display: flex;
            gap: 10px;
        }

        .btn {
            width: 100%;
            padding: 12px;
            background: #00b894;
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
            transition: background 0.3s;
        }

        .btn:hover {
            background: #55efc4;
        }

        .error {
            color: #d63031;
            background: #ffeaea;
            padding: 10px;
            border-radius: 6px;
            margin-bottom: 15px;
            text-align: center;
        }
    </style>
</head>
<body>
<!-- NAVBAR -->
<div class="navbar">
    <div>
        <a href="kitaplar">📚 Kitaplar</a>
        <a href="sepet">🛒 Sepetim</a>
    </div>
    <div>
        <a href="profil">👤 Profilim</a>
    </div>
</div>

<div class="container">
    <h1>💳 Ödeme Bilgileri</h1>

    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <form action="payment" method="post">
        <div class="form-group">
            <label>Kart Üzerindeki İsim</label>
            <input type="text" name="adSoyad" placeholder="Ad Soyad" required />
        </div>

        <div class="form-group">
            <label>Kart Numarası</label>
            <input type="text" name="kartNo" placeholder="4111 1111 1111 1111" maxlength="19" required />
        </div>

        <div class="row">
            <div class="form-group" style="flex:1;">
                <label>Son Kullanma Ay</label>
                <input type="text" name="ay" placeholder="AA" maxlength="2" required />
            </div>
            <div class="form-group" style="flex:1;">
                <label>Son Kullanma Yıl</label>
                <input type="text" name="yil" placeholder="YY" maxlength="2" required />
            </div>
            <div class="form-group" style="flex:1;">
                <label>CVC</label>
                <input type="text" name="cvc" placeholder="123" maxlength="4" required />
            </div>
        </div>

        <button type="submit" class="btn">✅ Ödeme Yap</button>
    </form>
</div>
</body>
</html>
