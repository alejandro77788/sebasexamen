<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Muro - Comentarios</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/estilos/estilo-comentarios.css">
</head>
<body>
 <%
    List<String> usuarios = (List<String>) request.getAttribute("usuarios");
    List<String> resenias = (List<String>) request.getAttribute("resenias");
%>

<% if (usuarios != null && !usuarios.isEmpty()) { %>

    <% for (int i = 0; i < usuarios.size(); i++) { %>
        <div>
            <strong><%= usuarios.get(i) %></strong><br>
            <p><%= resenias.get(i) %></p>
            <hr>
        </div>
    <% } %>

<% } else { %>

    <p>No hay reseñas publicadas todavía.</p>

<% } %>

<br>

<a href="<%= request.getContextPath() %>/vistas/index.jsp">
    Volver al inicio
</a>
</body>
</html>
