<%-- 
    Document   : listar
    Created on : 17/05/2026
    Author     : Javier R. Tamayo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>SIACRE - Lista de Usuarios</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/styles.css">
</head>
<body>
    <jsp:include page="/WEB-INF/views/fragments/header.jsp"/>
    
    <div class="container">
        <h2>Gestión de Usuarios</h2>
        
        <a href="${pageContext.request.contextPath}/usuarios/nuevo" class="btn btn-nuevo">Nuevo Usuario</a>
        
        <c:if test="${not empty error}">
            <div class="mensaje-error">${error}</div>
        </c:if>
        
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nombres</th>
                    <th>Apellidos</th>
                    <th>Correo</th>
                    <th>Rol</th>
                    <th>Estado</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="u" items="${usuarios}">
                    <tr>
                        <td>${u.id}</td>
                        <td>${u.nombres}</td>
                        <td>${u.apellidos}</td>
                        <td>${u.correo}</td>
                        <td>${u.id_rol == 1 ? 'Administrador' : 'Usuario'}</td>
                        <td>${u.estado == 1 ? '✅ Activo' : 'Inactivo'}</td>
                        <td class="acciones">
                            <a href="${pageContext.request.contextPath}/usuarios/editar/${u.id}" class="btn btn-editar">Editar</a>
                            <a href="${pageContext.request.contextPath}/usuarios/eliminar/${u.id}" class="btn btn-eliminar" onclick="return confirm('¿Eliminar este usuario?')">Eliminar</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</body>
</html>