package dao;

import entidades.Incidencia;
import java.sql.*;
import java.util.ArrayList;

public class DaoIncidencia implements IDAO<Incidencia> {
    private String DB_JDBC_DRIVER = "org.h2.Driver";
    private String DB_URL = "jdbc:h2:file:C:\\Users\\luky1\\OneDrive\\Desktop\\2Proyecto laboratorio 1\\miBase";
    private String DB_USER = "lucas";
    private String DB_PASSWORD = "";

    @Override
    public void agregar(Incidencia elemento) throws DaoException {
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            Class.forName(DB_JDBC_DRIVER);
            PreparedStatement ps = connection.prepareStatement("INSERT INTO Incidencia VALUES(?,?,?,?,?,?)");
            ps.setInt(1, elemento.getId());
            ps.setString(2, elemento.getDescripcion());
            ps.setInt(3, elemento.getHorasEstimadas());
            ps.setInt(4, elemento.getHorasInvertidas());
            ps.setString(5, elemento.getEstado());
            ps.setInt(6, elemento.getProyectoId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new DaoException("Error al agregar incidencia");
        }
    }

    @Override
    public void modificar(Incidencia elemento) throws DaoException {
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            Class.forName(DB_JDBC_DRIVER);
            PreparedStatement ps = connection.prepareStatement("UPDATE Incidencia SET descripcion=?, horasEstimadas=?, horasInvertidas=?, estado=?, proyectoId=? WHERE id=?");
            ps.setString(1, elemento.getDescripcion());
            ps.setInt(2, elemento.getHorasEstimadas());
            ps.setInt(3, elemento.getHorasInvertidas());
            ps.setString(4, elemento.getEstado());
            ps.setInt(5, elemento.getProyectoId());
            ps.setInt(6, elemento.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new DaoException("Error al modificar incidencia");
        }
    }

    @Override
    public void eliminar(int id) throws DaoException {
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            Class.forName(DB_JDBC_DRIVER);
            PreparedStatement ps = connection.prepareStatement("DELETE FROM Incidencia WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new DaoException("Error al eliminar incidencia");
        }
    }

    @Override
    public Incidencia consultar(int id) throws DaoException {
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            Class.forName(DB_JDBC_DRIVER);
            PreparedStatement ps = connection.prepareStatement("SELECT * FROM Incidencia WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Incidencia(rs.getInt("id"), rs.getString("descripcion"), rs.getInt("horasEstimadas"),
                        rs.getInt("horasInvertidas"), rs.getString("estado"), rs.getInt("proyectoId"));
            }
        } catch (Exception e) {
            throw new DaoException("Error al consultar incidencia");
        }
        return null;
    }

    @Override
    public ArrayList<Incidencia> consultarTodos() throws DaoException {
        return new ArrayList<>(); // No lo usamos completo, usamos el filtro por proyecto
    }

    // EL MÉTODO CLAVE PARA LOS REPORTES
    public ArrayList<Incidencia> consultarPorProyecto(int idProyecto) {
        ArrayList<Incidencia> lista = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            Class.forName(DB_JDBC_DRIVER);
            PreparedStatement ps = connection.prepareStatement("SELECT * FROM Incidencia WHERE proyectoId = ?");
            ps.setInt(1, idProyecto);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Incidencia(rs.getInt("id"), rs.getString("descripcion"), rs.getInt("horasEstimadas"),
                        rs.getInt("horasInvertidas"), rs.getString("estado"), rs.getInt("proyectoId")));
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return lista;
    }
}