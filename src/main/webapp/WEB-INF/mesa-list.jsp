<%--
  Created by IntelliJ IDEA.
  User: User
  Date: 8/2/2026
  Time: 12:54
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Mesas - List</title>
    <link href="https://fonts.googleapis.com/css2?family=Great+Vibes&family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">

    <style>
        body{
            margin:0;
            font-family:Inter, sans-serif;
            background:
                    linear-gradient(rgba(0,0,0,.6),rgba(0,0,0,.6)),
                    url("${pageContext.request.contextPath}/assets/FONDO_RESTAURANT.png ");
            background-size:cover;
            color:#3b2a1a;
        }
        .page-title{
            text-align:center;
            color:#fff;
            padding:30px 10px 10px;
        }
        .page-title h1{
            font-family:'Great Vibes',cursive;
            font-size:52px;
            margin:0;
        }
        .panel{
            width:90%;
            max-width:1100px;
            margin:20px auto 40px;
            background:#f5e6d3;
            border-radius:16px;
            padding:25px;
            box-shadow:0 15px 40px rgba(0,0,0,.45);
        }
        .topbar{
            display:flex;
            justify-content:space-between;
            align-items:center;
            padding-bottom:10px;
            border-bottom:1px solid #e0cbb5;
        }

        .topbar h3{
            margin:0;
            font-weight:600;
            letter-spacing:1px;
            color:#5a3a1e;
        }

        .btn{
            padding:6px 12px;
            border-radius:6px;
            font-size:13px;
            color: #d7c2ad;
            text-decoration: none;
            font-weight: bolder;
        }

        .btn-new{
            background:#c96a1b;
            padding:10px 18px;
            border-radius:10px;
            box-shadow:0 4px 10px rgba(0,0,0,.25);
        }
        .btn-new:hover{
            background:#b85d14;
        }

        .btn-edit{ background:#2e7d32; }
        .btn-del{ background:#b71c1c; }
        .btn-home{ background:#5d4037; }
        .btn-edit:hover{ background:#256628; }
        .btn-del:hover{ background:#9f1616; }

        table{
            width:100%;
            border-collapse:collapse;
            background:#fff8ef;
            border-radius:12px;
            overflow:hidden;
            text-align: center;

        }

        th{
            font-family:"Playfair Display", serif !important;
            background:#6d3f1f;
            color:#fff;
            padding:14px 12px;
            font-weight:500;
        }

        td{
            padding:12px;
            font-size:14px;
        }

        tr:hover{
            background:#fdebd7;
        }

        .actions a{
            margin-right:6px;
        }

        .footer-bar{
            text-align:center;
            margin-top:18px;
        }
    </style>
</head>
<body>
<div class="page-title">
    <h1>Sistema de Mesas</h1>
</div>
<c:if test="${not empty error}">
    <div class="msg error"><c:out value="${error}"/></div>
</c:if>
<div class="panel">
    <div class="topbar">
        <h3>MESAS</h3>
        <a class="btn btn-new" href="${pageContext.request.contextPath}/mesas?action=new">
           + Nueva Mesa
        </a>
    </div>
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Número</th>
                <th>Capacidad</th>
                <th>Ubicación</th>
                <th>Estado</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>

        <c:choose>
            <c:when test="${empty mesas}">
                <tr>
                    <td colspan="6">No hay registros.</td>
                </tr>
            </c:when>

            <c:otherwise>
                <c:forEach var="m" items="${mesas}">
                    <tr>
                        <td><c:out value="${m.idMesa}"/></td>
                        <td><c:out value="${m.numero}"/></td>
                        <td><c:out value="${m.capacidad}"/></td>
                        <td><c:out value="${m.ubicacion}"/></td>
                        <td><c:out value="${m.estado}"/></td>
                        <td class="actions">
                            <a class="btn btn-edit" href="${pageContext.request.contextPath}/mesas?action=edit&id=${m.idMesa}">
                                Editar
                            </a>

                            <a class="btn btn-del" href="${pageContext.request.contextPath}/mesas?action=delete&id=${m.idMesa}"
                               onclick="return confirm('¿Eliminar esta mesa?');">
                                Eliminar
                            </a>
                        </td>
                    </tr>
                </c:forEach>
            </c:otherwise>
        </c:choose>

        </tbody>
    </table>
        <div class="footer-bar">
            <a class="btn btn-home"
               href="${pageContext.request.contextPath}/index.jsp">
                ← Volver al Inicio
            </a>
        </div>
</div>
</body>
</html>
