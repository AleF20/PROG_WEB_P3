<%--
  Created by IntelliJ IDEA.
  User: User
  Date: 8/2/2026
  Time: 13:25
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8"/>
  <title>Mesa - Form</title>
  <link href="https://fonts.googleapis.com/css2?family=Great+Vibes&family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
  <style>

    body{
      margin:0;
      font-family:Poppins,sans-serif;
      background:
              linear-gradient(rgba(0,0,0,.65),rgba(0,0,0,.65)),
              url("${pageContext.request.contextPath}/assets/FONDO_RESTAURANT.png");
      background-size:cover;
      background-position:center;
      height:100vh;
      display:flex;
      align-items:center;
      justify-content:center;
    }

    .card-form{
      width:420px;
      background:#f5e6d3;
      border-radius:18px;
      box-shadow:0 20px 50px rgba(0,0,0,.55);
      overflow:hidden;
    }

    .card-header{
      background:#8b3f1f;
      color:white;
      text-align:center;
      padding:16px;
      font-family:'Great Vibes',cursive;
      font-size:34px;
    }

    .card-body{
      padding:22px 26px;
    }

    .form-row{
      margin-bottom:14px;
    }

    label{
      font-weight:600;
      font-size:14px;
      display:block;
      margin-bottom:6px;
    }

    input, select, textarea{
      width:100%;
      padding:9px 10px;
      border-radius:8px;
      border:1px solid #d7c2ad;
      font-size:14px;
      background:#fffaf3;
    }

    textarea{
      resize:vertical;
    }

    .form-actions{
      display:flex;
      justify-content:space-between;
      margin-top:18px;
    }

    .btn{
      width:48%;
      padding:11px;
      border:none;
      border-radius:10px;
      font-size:15px;
      font-weight:600;
      cursor:pointer;
      color:white;
    }

    .btn-save{
      background:#2e7d32;
    }

    .btn-cancel{
      background:#b71c1c;
    }

    .btn:hover{
      opacity:.9;
    }

    .error-box{
        background:#fdecea;
        color:#7f1d1d;
        padding:15px 20px;
        border-radius:10px;
        margin-bottom:20px;
        font-weight:500;
        box-shadow:0 8px 20px rgba(0,0,0,.25);
    }

    .error-box a{
      display:inline-block;
      margin-top:10px;
      padding:10px 20px;
      background:#b71c1c;
      color:white;
      text-decoration:none;
      border-radius:8px;
      font-weight:600;
      font-size:14px;
      transition:opacity .3s;
    }

    .error-box a:hover{
      opacity:.9;
    }

  </style>

</head>

<body>

  <c:set var="isUpdate" value="${formAction == 'update'}"/>

  <div class="card-form">
      <div class="card-header">
        <c:choose>
          <c:when test="${isUpdate}">Editar Mesa</c:when>
          <c:otherwise>Nueva Mesa</c:otherwise>
        </c:choose>
      </div>


    <div class="card-body">
    <c:if test="${not empty error}">
            <div class="error-box">
                    ${error}
                <br>
                <a href="javascript:history.back()">
                    ← Volver
                </a>
            </div>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/mesas">

        <input type="hidden" name="action" value="${formAction}"/>

        <!-- ID solo en update -->
        <c:if test="${isUpdate}">
          <input type="hidden" name="id_mesa" value="${mesa.idMesa}"/>

          <div class="field">
            <label>ID:</label>
            <span><c:out value="${mesa.idMesa}"/></span>
          </div>
        </c:if>

        <div class="form-row">
          <label>Número:</label>
          <input type="number"
                 name="numero"
                 value="${mesa.numero}"
                 min="1"
                 required/>
        </div>

        <div class="form-row">
          <label>Capacidad:</label>
          <input type="number"
                 name="capacidad"
                 value="${mesa.capacidad}"
                 min="1"
                 max="20"
                 required/>
        </div>

        <div class="form-row">
          <label>Ubicación:</label>
          <input type="text"
                 name="ubicacion"
                 value="${mesa.ubicacion}"
                 maxlength="100"
                 required/>
        </div>

        <div class="form-row">
          <label>Estado:</label>
          <select name="estado" required>
            <option value="">-- Seleccione --</option>
            <option value="LIBRE" ${mesa.estado=='LIBRE'?'selected':''}>LIBRE</option>
            <option value="OCUPADA" ${mesa.estado=='OCUPADA'?'selected':''}>OCUPADA</option>
            <option value="RESERVADA" ${mesa.estado=='RESERVADA'?'selected':''}>RESERVADA</option>
          </select>
        </div>

        <div class="form-actions">
          <button class="btn btn-save">Guardar</button>
          <a href="${pageContext.request.contextPath}/mesas">
            <button type="button" class="btn btn-cancel">Cancelar</button>
          </a>
        </div>
        </form>
    </div>
  </div>

</body>
</html>

