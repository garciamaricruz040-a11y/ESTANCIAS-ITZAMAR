<%@page import="java.util.List, model.Estancia, model.Reserva"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Reservas - Estancias Itzamar</title>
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
        %>

        <div class="card">
            <h1>Nueva Reserva</h1>
            <form action="estancias" method="post">
                <input type="hidden" name="operacion" value="reservar">

                <div class="form-group">
                    <label>Estancia disponible:</label>
                    <select name="estanciaId" required>
                        <%
                            List<Estancia> disponibles = (List<Estancia>) request.getAttribute("estanciasDisponibles");
                            if (disponibles != null) {
                                for (Estancia est : disponibles) {
                        %>
                            <option value="<%= est.getId() %>">
                                <%= est.getNombre() %> ($<%= String.format("%.2f", est.getPrecioNoche()) %>/noche)
                            </option>
                        <%
                                }
                            }
                        %>
                    </select>
                </div>

                <div class="form-group">
                    <label>Nombre del huésped:</label>
                    <input type="text" name="huespedNombre" required>
                </div>

                <div class="form-group">
                    <label>Número de noches:</label>
                    <input type="number" name="noches" min="1" required>
                </div>

                <button class="btn btn-primary" type="submit">Confirmar Reserva</button>
            </form>
        </div>

        <div class="card">
            <h2>Reservas Registradas</h2>
            <div class="table-wrap">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Estancia</th>
                            <th>Huésped</th>
                            <th>Noches</th>
                            <th>Total</th>
                        </tr>
                    </thead>
                    <tbody>
                    <%
                        List<Reserva> reservas = (List<Reserva>) request.getAttribute("reservas");
                        if (reservas != null && !reservas.isEmpty()) {
                            for (Reserva r : reservas) {
                    %>
                        <tr>
                            <td><%= r.getId() %></td>
                            <td><strong><%= r.getNombreEstancia() %></strong></td>
                            <td><%= r.getHuespedNombre() %></td>
                            <td><%= r.getNoches() %></td>
                            <td>$<%= String.format("%.2f", r.getTotal()) %></td>
                        </tr>
                    <%
                            }
                        } else {
                    %>
                        <tr><td colspan="5">Sin reservas registradas.</td></tr>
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
