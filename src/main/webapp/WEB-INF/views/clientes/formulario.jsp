<%-- 
    Document   : formulario
    Created on : 17/05/2026
    Author     : Javier R. Tamayo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>SIACRE - Nuevo Cliente y Solicitud de Crédito</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/styles.css">
</head>
<body class="sin-header">
    <div class="form-wrapper">
        <div class="form-card">
            <h2>Registro Completo de Cliente</h2>
            
            <c:if test="${param.error != null}">
                <div class="mensaje-error">Error en el registro, intente nuevamente.</div>
            </c:if>
            
            <form:form action="${pageContext.request.contextPath}/clientes/guardar_completo" method="post" modelAttribute="cliente">
                <h3 style="color:#0A1F44; margin-bottom:15px;">Datos del Cliente</h3>
                
                <div class="form-group">
                    <label>Tipo Documento:</label>
                    <form:select path="tipo_documento">
                        <form:option value="CC">Cédula Ciudadanía</form:option>
                        <form:option value="NIT">NIT</form:option>
                        <form:option value="CE">Cédula Extranjería</form:option>
                        <form:option value="PA">Pasaporte</form:option>
                    </form:select>
                </div>
                
                <div class="form-group">
                    <label>Número Documento:</label>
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
                
                <h3 style="color:#0A1F44; margin:20px 0 15px;">Solicitud de Crédito</h3>
                
                <div class="form-group">
                    <label>Monto Solicitado:</label>
                    <form:input path="solicitud.monto" type="number" step="0.01" required="true"/>
                </div>
                
                <div class="form-group">
                    <label>Datos de Evaluación:</label>
                    <form:textarea path="solicitud.datos_evaluacion" rows="4" placeholder="Ej: Tiempo en el sector, historial de compras..."/>
                </div>
                
                <div class="form-group">
                    <label>⭐ Puntaje Score (0-500):</label>
                    <form:input path="solicitud.puntaje_score" type="number" step="0.01" min="0" max="500" required="true"/>
                </div>
                
                <div class="btn-group">
                    <button type="submit" class="btn-guardar">Registrar</button>
                    <a href="${pageContext.request.contextPath}/clientes" class="btn btn-cancelar">Cancelar</a>
                </div>
            </form:form>
        </div>
    </div>
</body>
</html>