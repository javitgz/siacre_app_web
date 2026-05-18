<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<div class="container">
    <header>
        <h1>SIACRE - Sistema Integral de Análisis de Crédito</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/usuarios">Usuarios</a>
            <a href="${pageContext.request.contextPath}/clientes">Clientes</a>
            <a href="${pageContext.request.contextPath}/logout">Cerrar Sesión</a>
        </nav>
            <p>Bienvenido, <strong><c:out value="${sessionScope.usuario.nombres}"/> <c:out value="${sessionScope.usuario.apellidos}"/></strong> | 
        Rol: <c:choose>
            <c:when test="${sessionScope.usuario.id_rol == 1}">Administrador</c:when>
            <c:otherwise>Usuario Operativo</c:otherwise>
        </c:choose>
        </p>
    </header>
</div>
<script src="${pageContext.request.contextPath}/resources/js/toast.js"></script>
<script>
    // Mostrar toast si hay mensaje en sesión
    <c:if test="${not empty sessionScope.toast}">
        Toast.show('${sessionScope.toast}', '${sessionScope.toastType}');
        <% session.removeAttribute("toast"); %>
        <% session.removeAttribute("toastType"); %>
    </c:if>
</script>