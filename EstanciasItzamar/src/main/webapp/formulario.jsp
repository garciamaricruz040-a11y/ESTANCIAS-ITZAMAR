<%@page import="model.Estancia"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Formulario de Estancia - Estancias Itzamar</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
    <%
        Estancia e = (Estancia) request.getAttribute("estancia");
        boolean editando = (e != null);
        String error = (String) request.getAttribute("error");
    %>
    <nav class="navbar">
        <a class="brand" href="index.jsp">Estancias Itzamar</a>
        <div class="nav-links">
            <a href="estancias">Estancias</a>
            <a href="estancias?accion=reservas">Reservas</a>
        </div>
    </nav>

    <main class="container">
        <div class="card">
            <h1><%= editando ? "Editar Estancia" : "Registrar Nueva Estancia" %></h1>

            <% if (error != null) { %>
                <div class="alert alert-error"><%= error %></div>
            <% } %>

            <form action="estancias" method="post">
                <% if (editando) { %>
                    <input type="hidden" name="id" value="<%= e.getId() %>">
                <% } %>

                <div class="form-group">
                    <label>Nombre:</label>
                    <input type="text" name="nombre" value="<%= editando ? e.getNombre() : "" %>" required>
                </div>

                <div class="form-group">
                    <label>Ubicación:</label>
                    <input type="text" name="ubicacion" value="<%= editando ? e.getUbicacion() : "" %>" required>
                </div>

                <div class="form-group">
                    <label>Precio por noche ($):</label>
                    <input type="number" step="0.01" name="precioNoche" value="<%= editando ? e.getPrecioNoche() : "" %>" required>
                </div>

                <div class="form-group">
                    <label>Capacidad (personas):</label>
                    <input type="number" name="capacidad" value="<%= editando ? e.getCapacidad() : "" %>" required>
                </div>

                <div class="form-group">
                    <label class="checkbox-label">
                        <input type="checkbox" name="disponible" <%= (!editando || e.isDisponible()) ? "checked" : "" %>>
                        Disponible
                    </label>
                </div>

                <div class="btn-group">
                    <button class="btn btn-primary" type="submit">Guardar</button>
                    <a class="btn btn-secondary" href="estancias">Cancelar</a>
                </div>
            </form>
        </div>
    </main>
</body>
</html>
