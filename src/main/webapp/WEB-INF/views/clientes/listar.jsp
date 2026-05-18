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
    <title>SIACRE - Lista de Clientes</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/styles.css">
</head>
<body>
    <jsp:include page="/WEB-INF/views/fragments/header.jsp"/>
    
    <div class="container">
        <h2>Clientes Registrados</h2>
        
        <a href="${pageContext.request.contextPath}/clientes/nuevo" class="btn btn-nuevo">Registrar Cliente</a>
        
        <c:if test="${param.exito != null}">
            <div class="mensaje-exito">✅ Operación exitosa</div>
        </c:if>
        
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Tipo Doc.</th>
                    <th>Documento</th>
                    <th>Nombres</th>
                    <th>Apellidos</th>
                    <th>Correo</th>
                    <th>Teléfono</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="c" items="${clientes}">
                    <tr>
                        <td>${c.id}</td>
                        <td>${c.tipo_documento}</td>
                        <td>${c.documento}</td>
                        <td>${c.nombres}</td>
                        <td>${c.apellidos}</td>
                        <td>${c.correo}</td>
                        <td>${c.telefono}</td>
                        <td class="acciones">
                            <a href="${pageContext.request.contextPath}/clientes/ver/${c.id}" class="btn btn-ver">Ver</a>
                            <a href="${pageContext.request.contextPath}/clientes/editar/${c.id}" class="btn btn-editar">Editar</a>
                            <a href="${pageContext.request.contextPath}/clientes/eliminar/${c.id}" class="btn btn-eliminar" onclick="return confirm('¿Eliminar este cliente?')">Eliminar</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</body>
</html>