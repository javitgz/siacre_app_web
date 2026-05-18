<%-- 
    Document   : formulario
    Created on : 17/05/2026, 6:42:25 p. m.
    Author     : Javier R. Tamayo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>SIACRE - ${usuario.id == 0 ? 'Nuevo' : 'Editar'} Usuario</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/styles.css">
</head>
<body class="sin-header">
    <div class="form-wrapper">
        <div class="form-card">
            <h2>${usuario.id == 0 ? 'Nuevo Usuario' : 'Editar Usuario'}</h2>
            
            <form:form action="${pageContext.request.contextPath}/usuarios/guardar" method="post" modelAttribute="usuario">
                <form:hidden path="id"/>
                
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
                    <label> Contraseña:</label>
                    <form:password path="clave"/>
                    <small style="display:block; margin-top:5px; color:#94A3B8; font-size:11px;"> Si deja vacío en edición, no se modificará la contraseña.</small>
                </div>
                
                <div class="form-group">
                    <label> Rol:</label>
                    <form:select path="id_rol">
                        <form:option value="1">Administrador</form:option>
                        <form:option value="2">Usuario Operativo</form:option>
                    </form:select>
                </div>
                
                <div class="form-group">
                    <label>Estado:</label>
                    <form:select path="estado">
                        <form:option value="1">Activo</form:option>
                        <form:option value="0">Inactivo</form:option>
                    </form:select>
                </div>
                
                <div class="btn-group">
                    <button type="submit" class="btn-guardar">Guardar</button>
                    <a href="${pageContext.request.contextPath}/usuarios" class="btn btn-cancelar">Cancelar</a>
                </div>
            </form:form>
        </div>
    </div>
</body>
</html>