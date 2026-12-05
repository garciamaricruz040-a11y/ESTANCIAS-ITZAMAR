package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Estancia;
import model.Reserva;

public class EstanciaDAO {

    public List<Estancia> listarEstancias(String soloDisponibles) throws SQLException {
        List<Estancia> lista = new ArrayList<>();
        String sql = "true".equals(soloDisponibles)
                ? "SELECT * FROM estancias WHERE disponible = TRUE ORDER BY id DESC"
                : "SELECT * FROM estancias ORDER BY id DESC";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Estancia e = new Estancia(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("ubicacion"),
                        rs.getDouble("precio_noche"),
                        rs.getInt("capacidad"),
                        rs.getBoolean("disponible")
                );
                lista.add(e);
            }
        }
        return lista;
    }

    public Estancia buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM estancias WHERE id = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Estancia(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("ubicacion"),
                            rs.getDouble("precio_noche"),
                            rs.getInt("capacidad"),
                            rs.getBoolean("disponible")
                    );
                }
            }
        }
        return null;
    }

    public void insertarEstancia(Estancia e) throws SQLException {
        String sql = "INSERT INTO estancias (nombre, ubicacion, precio_noche, capacidad, disponible) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getUbicacion());
            ps.setDouble(3, e.getPrecioNoche());
            ps.setInt(4, e.getCapacidad());
            ps.setBoolean(5, e.isDisponible());
            ps.executeUpdate();
        }
    }

    public void actualizarEstancia(Estancia e) throws SQLException {
        String sql = "UPDATE estancias SET nombre = ?, ubicacion = ?, precio_noche = ?, capacidad = ?, disponible = ? WHERE id = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getUbicacion());
            ps.setDouble(3, e.getPrecioNoche());
            ps.setInt(4, e.getCapacidad());
            ps.setBoolean(5, e.isDisponible());
            ps.setInt(6, e.getId());
            ps.executeUpdate();
        }
    }

    public void eliminarEstancia(int id) throws SQLException {
        String sql = "DELETE FROM estancias WHERE id = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public void crearReserva(Reserva r) throws SQLException {
        String sqlInsert = "INSERT INTO reservas (estancia_id, huesped_nombre, noches, total) VALUES (?, ?, ?, ?)";
        String sqlUpdate = "UPDATE estancias SET disponible = FALSE WHERE id = ?";

        try (Connection con = ConexionBD.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement psInsert = con.prepareStatement(sqlInsert);
                 PreparedStatement psUpdate = con.prepareStatement(sqlUpdate)) {

                psInsert.setInt(1, r.getEstanciaId());
                psInsert.setString(2, r.getHuespedNombre());
                psInsert.setInt(3, r.getNoches());
                psInsert.setDouble(4, r.getTotal());
                psInsert.executeUpdate();

                psUpdate.setInt(1, r.getEstanciaId());
                psUpdate.executeUpdate();

                con.commit();
            } catch (SQLException ex) {
                con.rollback();
                throw ex;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    public List<Reserva> listarReservas() throws SQLException {
        List<Reserva> lista = new ArrayList<>();
        String sql = "SELECT r.id, r.estancia_id, e.nombre AS nombre_estancia, r.huesped_nombre, r.noches, r.total "
                   + "FROM reservas r INNER JOIN estancias e ON r.estancia_id = e.id ORDER BY r.id DESC";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Reserva r = new Reserva();
                r.setId(rs.getInt("id"));
                r.setEstanciaId(rs.getInt("estancia_id"));
                r.setNombreEstancia(rs.getString("nombre_estancia"));
                r.setHuespedNombre(rs.getString("huesped_nombre"));
                r.setNoches(rs.getInt("noches"));
                r.setTotal(rs.getDouble("total"));
                lista.add(r);
            }
        }
        return lista;
    }
}
