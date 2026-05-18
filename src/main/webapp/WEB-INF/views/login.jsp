<%-- 
    Document   : login
    Created on : 17/05/2026
    Author     : Javier R. Tamayo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>SIACRE - Inicio de Sesión</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/styles.css">
</head>
<body>
    <div class="login-wrapper">
        <div class="login-card">
            <div class="login-logo">
                <!-- Cambie la ruta de la imagen según su logo -->
                <img src="${pageContext.request.contextPath}/resources/images/logo-siacre.png" alt="SIACRE Logo">
            </div>
            
            <c:if test="${not empty error}">
                <div class="error-message">
                    ${error}
                </div>
            </c:if>
            
            <form action="${pageContext.request.contextPath}/login" method="post">
                <div class="login-form-group">
                    <label>Correo electrónico</label>
                    <input type="email" name="correo" required placeholder="usuario@ejemplo.com">
                </div>
                
                <div class="login-form-group">
                    <label>Contraseña</label>
                    <input type="password" name="clave" required placeholder="Ingrese su contraseña">
                </div>
                
                <button type="submit" class="login-btn">Ingresar</button>
            </form>
            
            <div class="login-footer">
                Sistema Integral de Análisis de Crédito
            </div>
        </div>
    </div>
    <script src="${pageContext.request.contextPath}/resources/js/toast.js"></script>
    <script>
        // Mostrar toast si hay parámetros de error
        const urlParams = new URLSearchParams(window.location.search);
        if (urlParams.has('error')) {
            Toast.show(decodeURIComponent(urlParams.get('error')), 'error');
            // Limpiar URL
            const newUrl = window.location.pathname;
            window.history.replaceState({}, document.title, newUrl);
        }
    </script>
</body>
</html>