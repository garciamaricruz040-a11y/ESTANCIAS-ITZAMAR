package controller;

import exception.ValidacionNegocioException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import model.Estancia;
import service.GestorEstanciasService;

@WebServlet("/estancias")
public class EstanciaServlet extends HttpServlet {

    private final GestorEstanciasService service = new GestorEstanciasService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        try {
            switch (accion) {
                case "nuevo":
                    request.getRequestDispatcher("formulario.jsp").forward(request, response);
                    break;
                case "editar":
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    Estancia estanciaEditar = service.obtenerEstancia(idEditar);
                    request.setAttribute("estancia", estanciaEditar);
                    request.getRequestDispatcher("formulario.jsp").forward(request, response);
                    break;
                case "eliminar":
                    int idEliminar = Integer.parseInt(request.getParameter("id"));
                    service.eliminarEstancia(idEliminar);
                    request.getSession().setAttribute("mensajeExito", "Estancia eliminada correctamente.");
                    response.sendRedirect("estancias");
                    break;
                case "reservas":
                    request.setAttribute("estanciasDisponibles", service.obtenerEstancias("true"));
                    request.setAttribute("reservas", service.obtenerReservas());
                    request.getRequestDispatcher("reservas.jsp").forward(request, response);
                    break;
                default:
                    String soloDisp = request.getParameter("disponibles");
                    request.setAttribute("estancias", service.obtenerEstancias(soloDisp));
                    request.setAttribute("reporte", service.generarReporte());
                    request.getRequestDispatcher("estancias.jsp").forward(request, response);
                    break;
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "El identificador proporcionado no es válido.");
            request.getRequestDispatcher("estancias.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("error", "Error de base de datos: " + e.getMessage());
            request.getRequestDispatcher("estancias.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String operacion = request.getParameter("operacion");

        try {
            if ("reservar".equals(operacion)) {
                int estanciaId = Integer.parseInt(request.getParameter("estanciaId"));
                String huesped = request.getParameter("huespedNombre");
                int noches = Integer.parseInt(request.getParameter("noches"));
                service.registrarReserva(estanciaId, huesped, noches);
                request.getSession().setAttribute("mensajeExito", "Reserva registrada con éxito.");
                response.sendRedirect("estancias?accion=reservas");
                return;
            }

            String idStr = request.getParameter("id");
            int id = (idStr != null && !idStr.isEmpty()) ? Integer.parseInt(idStr) : 0;
            String nombre = request.getParameter("nombre");
            String ubicacion = request.getParameter("ubicacion");
            double precioNoche = Double.parseDouble(request.getParameter("precioNoche"));
            int capacidad = Integer.parseInt(request.getParameter("capacidad"));
            boolean disponible = request.getParameter("disponible") != null;

            Estancia estancia = new Estancia(nombre, ubicacion, precioNoche, capacidad, disponible);
            if (id > 0) {
                estancia.setId(id);
            }

            service.guardarEstancia(estancia);
            request.getSession().setAttribute("mensajeExito", "Estancia guardada correctamente.");
            response.sendRedirect("estancias");

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Verifica que precio, capacidad o noches sean números válidos.");
            request.getRequestDispatcher("formulario.jsp").forward(request, response);
        } catch (ValidacionNegocioException | SQLException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("formulario.jsp").forward(request, response);
        }
    }
}
