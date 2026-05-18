<%-- 
    Document   : editar
    Created on : 17/05/2026
    Author     : Javier R. Tamayo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>SIACRE - Editar Cliente</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/styles.css">
</head>
<body class="sin-header">
    <div class="form-wrapper">
        <div class="form-card">
            <h2>Editar Datos del Cliente</h2>
            
            <form:form action="${pageContext.request.contextPath}/clientes/actualizar" method="post" modelAttribute="cliente">
                <form:hidden path="id"/>
                <form:hidden path="id_usuario"/>
                
                <div class="form-group">
                    <label>Tipo Documento:</label>
                    <form:input path="tipo_documento" required="true"/>
                </div>
                
                <div class="form-group">
                    <label>Documento:</label>
                    <form:input path="documento" type="number" required="true"/>
                </div>
                
                <div class="form-group">
                    <label>Nombres:</label>
                    <form:input path="nombres" required="true"/>
                </div>
                
                <div class="form-group">
                    <label>Apellidos:</label>
                    <form:input path="apellidos" required="true"/>
                </div>
                
                <div class="form-group">
                    <label>Correo:</label>
                    <form:input path="correo" type="email" required="true"/>
                </div>
                
                <div class="form-group">
                    <label>Teléfono:</label>
                    <form:input path="telefono" required="true"/>
                </div>
                
                <div class="btn-group">
                    <button type="submit" class="btn-guardar">Actualizar</button>
                    <a href="${pageContext.request.contextPath}/clientes" class="btn btn-cancelar">Cancelar</a>
                </div>
            </form:form>
        </div>
    </div>
</body>
</html>