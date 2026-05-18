<%-- 
    Document   : ver
    Created on : 17/05/2026
    Author     : Javier R. Tamayo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>SIACRE - Detalle de Cliente</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/styles.css">
</head>
<body>
    <jsp:include page="/WEB-INF/views/fragments/header.jsp"/>
    
    <div class="container">
        <h2>Información del Cliente</h2>
        
        <table style="width: 50%; background:white; color:black;">
            <tr><th style="background:#FF9800;">ID:</th><td>${cliente.id}</td></tr>
            <tr><th style="background:#FF9800;">Tipo Documento:</th><td>${cliente.tipo_documento}</td></tr>
            <tr><th style="background:#FF9800;">Número Documento:</th><td>${cliente.documento}</td></tr>
            <tr><th style="background:#FF9800;">Nombre completo:</th><td>${cliente.nombres} ${cliente.apellidos}</td></tr>
            <tr><th style="background:#FF9800;">Correo:</th><td>${cliente.correo}</td></tr>
            <tr><th style="background:#FF9800;">Teléfono:</th><td>${cliente.telefono}</td></tr>
            <tr><th style="background:#FF9800;">Registrado por usuario ID:</th><td>${cliente.id_usuario}</td></tr>
        </table>
        
        <div style="margin-top: 20px;">
            <a href="${pageContext.request.contextPath}/clientes" class="btn btn-cancelar">Volver al listado</a>
        </div>
    </div>
</body>
</html>