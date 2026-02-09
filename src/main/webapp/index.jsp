<%--
  Created by IntelliJ IDEA.
  User: User
  Date: 8/2/2026
  Time: 12:39
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Restaurante | Inicio</title>
    <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:wght@600;700&family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Great+Vibes&family=Playfair+Display:wght@600;700&family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Poppins, sans-serif;
            color: white;
            background:
                    linear-gradient(rgba(0,0,0,.55), rgba(0,0,0,.55)),
                    url("${pageContext.request.contextPath}/assets/FONDO_RESTAURANT.png");
            background-size: cover;
            background-position: center;
            min-height: 100vh;
            display: flex;
            flex-direction: column;
        }

        header {
            text-align: center;
            padding: 60px 20px 30px;
        }

        header small {
            letter-spacing: 3px;
            font-size: 24px;
            opacity: .9;
        }

        header h1 {
            font-family: "Great Vibes", cursive;
            font-size: 90px;
            font-weight: bolder;
            margin: 12px 0 6px;
            letter-spacing: 0.5px;
            background: linear-gradient(90deg,#ffd180,#ffb300);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent ;
            -webkit-text-stroke: 0.1px #392b03;
        }

        header p {
            opacity: .85;
            font-size: 17px;
            font-weight: 300;
            letter-spacing: 0.5px;
        }

        .menu {
            display: flex;
            justify-content: center;
            gap: 40px;
            flex-wrap: wrap;
            padding: 40px 20px;
        }

        .card {
            width: 260px;
            padding: 28px;
            border-radius: 18px;
            text-align: center;
            text-decoration: none;
            color: white;
            box-shadow: 0 18px 45px rgba(0,0,0,.35);
            transition: .25s;
            backdrop-filter: blur(4px);
        }

        .card:hover {
            transform: translateY(-8px) scale(1.03);
        }

        .card .icon {
            width: 80px;
            height: 80px;
            margin: 0 auto 18px;
            border-radius: 50%;
            background: rgba(255,255,255,.08);
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .card .icon img {
            width: 70px;
            height: 70px;
            object-fit: contain;
            margin-bottom: 16px;
            filter: brightness(0) invert(1) opacity(.92);
        }

        .card h3 {
            margin: 8px 0;
            font-size: 21px;
            font-weight: 600;
        }

        .card span {
            font-size: 13px;
            opacity: 0.85;
            opacity: 0.9;
        }

        .mesas {
            background: linear-gradient(135deg, #c97a2b, #8d4b20);
        }
        .meseros {
            background: linear-gradient(135deg, #4f6f52, #2f4f38);
        }
        .ordenes {
            background: linear-gradient(135deg, #7b2d26, #4a1412);;
        }

        footer {
            margin-top: auto;
            text-align: center;
            padding: 18px;
            background: rgba(0,0,0,.55);
            font-size: 14px;
        }

    </style>
</head>
<body>
    <header>
        <small>BIENVENIDOS</small>
        <h1> restaurante Delicias </h1>
        <p>Gestiona tu restaurante de manera facil y rapida</p>
    </header>
    <div class="menu">
        <a class="card mesas" href="${pageContext.request.contextPath}/mesas">
            <div class="icon">
                <img src="${pageContext.request.contextPath}/assets/Mesas.png" alt="Mesas">
            </div>

            <h3>Gestion de Mesas</h3>
            <span>Administrar Mesas y capacidad</span>
        </a>
        <a class="card meseros" href="${pageContext.request.contextPath}/meseros">
            <div class="icon">
                <img src="${pageContext.request.contextPath}/assets/Meseros.png" alt="Meseros">
            </div>

            <h3>Gestion de Meseros</h3>
            <span>Administrar Meseros</span>
        </a>
        <a class="card ordenes" href="${pageContext.request.contextPath}/ordenes">
            <div class="icon">
                <img src="${pageContext.request.contextPath}/assets/ordenes.png" alt="Ordenes">
            </div>

            <h3>Gestion de Ordenes</h3>
            <span>Administrar Ordenes</span>
        </a>
    </div>
</body>
<footer>
    © 2026 Restaurante El Sabor
</footer>
</html>
