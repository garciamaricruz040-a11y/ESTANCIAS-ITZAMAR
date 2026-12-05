<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Estancias Itzamar</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
    <nav class="navbar">
        <a class="brand" href="index.jsp">Estancias Itzamar</a>
        <div class="nav-links">
            <a href="estancias">Panel de Estancias</a>
            <a href="estancias?accion=nuevo">Nueva Estancia</a>
            <a href="estancias?accion=reservas">Reservas</a>
        </div>
    </nav>

    <main class="container">
        <section class="hero">
            <h1>Estancias Itzamar</h1>
            <p>Plataforma web para administrar el catálogo de estancias, consultar métricas de ocupación y registrar reservaciones de forma rápida y segura.</p>
            <div class="btn-group" style="justify-content: center;">
                <a class="btn btn-primary" href="estancias">Ir al Panel de Estancias</a>
                <a class="btn btn-secondary" href="estancias?accion=reservas">Gestionar Reservas</a>
            </div>
        </section>
    </main>
</body>
</html>
