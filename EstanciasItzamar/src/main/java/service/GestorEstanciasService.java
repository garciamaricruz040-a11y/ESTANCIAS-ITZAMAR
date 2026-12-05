package service;

import dao.EstanciaDAO;
import exception.ValidacionNegocioException;
import java.sql.SQLException;
import java.util.List;
import model.Estancia;
import model.ReporteResumen;
import model.Reserva;

public class GestorEstanciasService {
    private final EstanciaDAO estanciaDAO = new EstanciaDAO();

    public void validarEstancia(Estancia e) throws ValidacionNegocioException {
        if (e.getNombre() == null || e.getNombre().trim().isEmpty()) {
            throw new ValidacionNegocioException("El nombre de la estancia es obligatorio.");
        }
        if (e.getUbicacion() == null || e.getUbicacion().trim().isEmpty()) {
            throw new ValidacionNegocioException("La ubicación es obligatoria.");
        }
        if (e.getPrecioNoche() <= 0) {
            throw new ValidacionNegocioException("El precio por noche debe ser mayor que 0.");
        }
        if (e.getCapacidad() < 1) {
            throw new ValidacionNegocioException("La capacidad mínima debe ser de al menos 1 huésped.");
        }
    }

    public List<Estancia> obtenerEstancias(String soloDisponibles) throws SQLException {
        List<Estancia> lista = estanciaDAO.listarEstancias(soloDisponibles);
        new BitacoraEstadisticasThread(lista).start();
        return lista;
    }

    public Estancia obtenerEstancia(int id) throws SQLException {
        return estanciaDAO.buscarPorId(id);
    }

    public void guardarEstancia(Estancia e) throws SQLException, ValidacionNegocioException {
        validarEstancia(e);
        if (e.getId() > 0) {
            estanciaDAO.actualizarEstancia(e);
        } else {
            estanciaDAO.insertarEstancia(e);
        }
    }

    public void eliminarEstancia(int id) throws SQLException {
        estanciaDAO.eliminarEstancia(id);
    }

    public void registrarReserva(int estanciaId, String huespedNombre, int noches)
            throws SQLException, ValidacionNegocioException {
        if (huespedNombre == null || huespedNombre.trim().isEmpty()) {
            throw new ValidacionNegocioException("El nombre del huésped es obligatorio.");
        }
        if (noches < 1) {
            throw new ValidacionNegocioException("El número de noches debe ser al menos 1.");
        }

        Estancia estancia = estanciaDAO.buscarPorId(estanciaId);
        if (estancia == null) {
            throw new ValidacionNegocioException("La estancia seleccionada no existe.");
        }
        if (!estancia.isDisponible()) {
            throw new ValidacionNegocioException("La estancia no está disponible actualmente.");
        }

        double total = estancia.getPrecioNoche() * noches;
        Reserva reserva = new Reserva(estanciaId, huespedNombre.trim(), noches, total);
        estanciaDAO.crearReserva(reserva);
    }

    public List<Reserva> obtenerReservas() throws SQLException {
        return estanciaDAO.listarReservas();
    }

    public ReporteResumen generarReporte() throws SQLException {
        List<Estancia> estancias = estanciaDAO.listarEstancias(null);
        List<Reserva> reservas = estanciaDAO.listarReservas();

        ReporteResumen reporte = new ReporteResumen();
        reporte.setTotalEstancias(estancias.size());

        int disponibles = 0;
        double sumaPrecios = 0;
        for (Estancia e : estancias) {
            if (e.isDisponible()) {
                disponibles++;
            }
            sumaPrecios += e.getPrecioNoche();
        }
        reporte.setEstanciasDisponibles(disponibles);
        reporte.setPrecioPromedio(estancias.isEmpty() ? 0 : sumaPrecios / estancias.size());

        double ingresos = 0;
        for (Reserva r : reservas) {
            ingresos += r.getTotal();
        }
        reporte.setIngresosReservas(ingresos);
        return reporte;
    }
}
