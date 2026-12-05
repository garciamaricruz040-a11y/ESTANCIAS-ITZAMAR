<%@page import="java.util.List, model.Estancia, model.ReporteResumen"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Estancias - Estancias Itzamar</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
    <nav class="navbar">
        <a class="brand" href="index.jsp">Estancias Itzamar</a>
        <div class="nav-links">
            <a href="estancias">Estancias</a>
            <a href="estancias?accion=reservas">Reservas</a>
        </div>
    </nav>

    <main class="container">
        <div class="card">
            <div class="toolbar">
                <h1 style="margin: 0;">Catálogo de Estancias</h1>
                <div class="btn-group">
                    <a class="btn btn-primary" href="estancias?accion=nuevo">+ Nueva Estancia</a>
                    <a class="btn btn-secondary" href="estancias">Ver Todas</a>
                    <a class="btn btn-secondary" href="estancias?disponibles=true">Solo Disponibles</a>
                </div>
            </div>

            <%
                String mensajeExito = (String) session.getAttribute("mensajeExito");
                if (mensajeExito != null) {
            %>
                <div class="alert alert-success"><%= mensajeExito %></div>
            <%
                    session.removeAttribute("mensajeExito");
                }
                String error = (String) request.getAttribute("error");
                if (error != null) {
            %>
                <div class="alert alert-error"><%= error %></div>
            <%
                }
                ReporteResumen rep = (ReporteResumen) request.getAttribute("reporte");
                if (rep != null) {
            %>
                <div class="stats-grid">
                    <div class="stat-box">
                        <span class="stat-label">Total de Estancias</span>
                        <span class="stat-value"><%= rep.getTotalEstancias() %></span>
                    </div>
                    <div class="stat-box">
                        <span class="stat-label">Disponibles</span>
                        <span class="stat-value"><%= rep.getEstanciasDisponibles() %></span>
                    </div>
                    <div class="stat-box">
                        <span class="stat-label">Precio Promedio / Noche</span>
                        <span class="stat-value">$<%= String.format("%.2f", rep.getPrecioPromedio()) %></span>
                    </div>
                    <div class="stat-box">
                        <span class="stat-label">Ingresos por Reservas</span>
                        <span class="stat-value">$<%= String.format("%.2f", rep.getIngresosReservas()) %></span>
                    </div>
                </div>
            <%
                }
            %>

            <div class="table-wrap">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Nombre</th>
                            <th>Ubicación</th>
                            <th>Precio/Noche</th>
                            <th>Capacidad</th>
                            <th>Estado</th>
                            <th>Acciones</th>
                        </tr>
                    </thead>
                    <tbody>
                    <%
                        List<Estancia> lista = (List<Estancia>) request.getAttribute("estancias");
                        if (lista != null && !lista.isEmpty()) {
                            for (Estancia e : lista) {
                    %>
                        <tr>
                            <td><%= e.getId() %></td>
                            <td><strong><%= e.getNombre() %></strong></td>
                            <td><%= e.getUbicacion() %></td>
                            <td>$<%= String.format("%.2f", e.getPrecioNoche()) %></td>
                            <td><%= e.getCapacidad() %> personas</td>
                            <td>
                                <span class="badge <%= e.isDisponible() ? "badge-ok" : "badge-busy" %>">
                                    <%= e.isDisponible() ? "Disponible" : "Reservada" %>
                                </span>
                            </td>
                            <td>
                                <a class="action-link" href="estancias?accion=editar&id=<%= e.getId() %>">Editar</a>
                                <a class="action-link delete" href="estancias?accion=eliminar&id=<%= e.getId() %>"
                                   onclick="return confirm('¿Eliminar esta estancia?');">Eliminar</a>
                            </td>
                        </tr>
                    <%
                            }
                        } else {
                    %>
                        <tr><td colspan="7">No hay estancias registradas.</td></tr>
                    <%
                        }
                    %>
                    </tbody>
                </table>
            </div>
        </div>
    </main>
</body>
</html>
